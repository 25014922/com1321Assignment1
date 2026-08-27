package service;

import product.Product;
import product.ProductCategory;
import product.ReportData;

import java.util.List;

import static service.Utils.getUserInput;

public class Products {

    public static final String GENERAL_MESSAGE = "Enter (1) to launch menu or any other key to exit";
    public static final String BLANK = "";


    public Product captureProduct() {
        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.println("**********************");

        Product newProduct = new Product();
        newProduct.setCode(getUserInput("Enter the product code: "));
        newProduct.setName(getUserInput("Enter the product name: "));
        newProduct.setCategory(selectProductCategory());
        newProduct.setWarranty(selectProductWarranty());
        newProduct.setPrice(Double.parseDouble(getUserInput("Enter the price for " + newProduct.getName() + ":")));
        newProduct.setStockLevel(getUserInput("Enter the stock level for " + newProduct.getName() + ":"));
        newProduct.setSupplier(getUserInput("Enter the supplier for ".concat(newProduct.getName()).concat(":")));

        return newProduct;
    }


    public void saveProduct(Product product, List<Product> allProducts) {
        allProducts.add(product);
        System.out.println("Product details has been saved successfully!!!");
    }


    public Product SearchProduct(String productCode, List<Product> allProducts) {
        return allProducts.stream().
                filter(product -> product.getCode().equalsIgnoreCase(productCode)).
                findFirst().orElse(null);
    }


    public void deleteProduct(String productCode, List<Product> allProducts) {
        Product product = allProducts.stream().filter(p -> p.getCode().equalsIgnoreCase(productCode)).findFirst().orElse(null);
        if (product != null) {
            if ("y".equalsIgnoreCase(getUserInput("Are you sure you want to delete product " +
                    product.getName() + " with product code " + productCode + "? Yes (y) or No (any other key) "))) {
                allProducts.remove(product);
                System.out.println("Successfully Deleted Product!!!!");
            }
        } else {
            System.out.println("No product found with Product code " + productCode);
        }
    }


    public void displayMenu(String userInput, List<Product> allProducts) {
        if (userInput.equalsIgnoreCase("1")) {
            System.out.println("(1) Capture a new product.");
            System.out.println("(2) Search for a Product.");
            System.out.println("(3) Update a product.");
            System.out.println("(4) Delete a product");
            System.out.println("(5) Print report");
            System.out.println("(6) Exit Application");

            String userInputChoice = getUserInput(BLANK);
            switch (userInputChoice) {
                case "1" -> {
                    Product product = captureProduct();
                    saveProduct(product, allProducts);
                    displayMenu(getUserInput(GENERAL_MESSAGE), allProducts);
                }
                case "2" -> {
                    Product product = SearchProduct(getUserInput("Please enter the product code to search"), allProducts);
                    if (product != null) {
                        showSearchResults(product);
                        displayMenu(getUserInput(GENERAL_MESSAGE), allProducts);
                    } else {
                        System.out.println("The product code cannot be located. Invalid product");
                        displayMenu(getUserInput(GENERAL_MESSAGE), allProducts);
                    }
                }
                case "3" -> {
                    updateProduct(getUserInput("Please enter the product code to update: "), allProducts);
                }

                case "4" -> {
                    deleteProduct(getUserInput("Please enter product code to delete"), allProducts);
                    displayMenu(getUserInput(GENERAL_MESSAGE), allProducts);
                }
                case "5" -> {
                    getReport(allProducts);
                }
                case "6" -> {
                    exitApplication();
                }
            }
        }
    }


    public void updateProduct(String userInput, List<Product> allProducts) {
        if (checkProductExist(userInput, allProducts)) {
            Product productToUpdate = getProductToUpdate(userInput, allProducts);
            updateWarranty(productToUpdate);
            updatePrice(productToUpdate);
            updateStockLevel(productToUpdate);
            System.out.println("Product details has been updated successfully");
        } else {
            System.out.println("No product found!!!!!");
        }
        displayMenu(getUserInput(GENERAL_MESSAGE), allProducts);
    }

    private void updateStockLevel(Product productToUpdate) {
        String userInput = getUserInput("Update the stock level? (y) Yes, (n) No");
        if (userInput.equalsIgnoreCase("y")) {
            String userInput1 = getUserInput("Enter the stock level for " + productToUpdate.getName() + " >> ");
            productToUpdate.setStockLevel(userInput1);
        }
    }


    private void updatePrice(Product productToUpdate) {
        String userInput = getUserInput("Update the product price? (y) Yes, (n) No");
        if (userInput.equalsIgnoreCase("y")) {
            productToUpdate.setPrice(Double.parseDouble(getUserInput("Enter the new price for " + productToUpdate.getName() + " >> ")));
        }
    }

    private void updateWarranty(Product productToUpdate) {
        String userInput = getUserInput("Update the warranty? (y) Yes, (n) No");
        if (userInput.equalsIgnoreCase("y")) {
            productToUpdate.setWarranty(selectProductWarranty());
        }
    }

    private Product getProductToUpdate(String userInput, List<Product> allProducts) {
        return allProducts.stream().filter(p -> p.getCode().equalsIgnoreCase(userInput)).findFirst().orElse(null);
    }

    private boolean checkProductExist(String userInput, List<Product> allProducts) {
        Product product = allProducts.stream().filter(p -> p.getCode().equalsIgnoreCase(userInput)).findFirst().orElse(null);
        return product != null;
    }

    private void getReport(List<Product> products) {
        System.out.println("PRODUCT REPORT");
        System.out.println("==============================================================");
        if (!products.isEmpty()) {
            double totalValue = 0.0;
            int i = 1;
            for (Product product : products) {
                System.out.println("PRODUCT " + i);
                System.out.println("--------------------------------------------------------------");
                System.out.println("PRODUCT CODE >> " + product.getCode());
                System.out.println("PRODUCT NAME >> " + product.getName());
                System.out.println("PRODUCT CATEGORY >> " + product.getCategory());
                System.out.println("PRODUCT WARRANTY >> " + product.getWarranty());
                System.out.println("PRODUCT PRICE >> " + product.getPrice());
                System.out.println("PRODUCT LEVEL >> " + product.getStockLevel());
                System.out.println("PRODUCT SUPPLIER >> " + product.getSupplier());
                System.out.println("--------------------------------------------------------------------");
                i++;
                totalValue = totalValue + product.getPrice();
            }
            ReportData reportData = new ReportData();
            reportData.setTotalCount(products.size());
            reportData.setProductValue(totalValue);
            reportData.setAverageProductValue(getAverageProductValue(products.size(), totalValue));

            System.out.println("===========================================================================");
            System.out.println("TOTAL PRODUCT COUNT: " + reportData.getTotalCount());
            System.out.println("TOTAL PRODUCT VALUE: " + reportData.getProductValue());
            System.out.println("AVERAGE PRODUCT VALUE: " + reportData.getAverageProductValue());
            System.out.println("===========================================================================");
        }

        displayMenu(getUserInput(GENERAL_MESSAGE), products);
    }

    private Integer getAverageProductValue(int size, Double totalValue) {
        return (int) (totalValue / size);
    }

    public void exitApplication() {
        return;
    }

    private void showSearchResults(Product product) {
        System.out.println("****************************************");
        System.out.println("PRODUCT SEARCH RESULTS");
        System.out.println("*****************************************");
        System.out.println("PRODUCT CODE: " + product.getCode());
        System.out.println("PRODUCT NAME: " + product.getName());
        System.out.println("PRODUCT WARRANTY: " + product.getWarranty());
        System.out.println("PRODUCT CATEGORY: " + product.getCategory().getDescription());
        System.out.println("PRODUCT PRICE: " + product.getPrice());
        System.out.println("PRODUCT STOCK LEVELS: " + product.getStockLevel());
        System.out.println("PRODUCT SUPPLIER: " + product.getSupplier());
        System.out.println("********************************************");
    }

    private String selectProductWarranty() {
        String chooseWarranty = getUserInput("Indicate the product Warranty. Enter (1) for 6 months or any other key for 2 years");
        if (chooseWarranty.equalsIgnoreCase("1")) {
            return "Six-months warranty";
        } else {
            return "Two-year warranty";
        }
    }

    private ProductCategory selectProductCategory() {
        System.out.println("Select the product category: ");
        for (ProductCategory category : ProductCategory.values()) {
            System.out.println(category.getDescription().concat(" - ").concat(category.getKey()));
        }
        ProductCategory category = ProductCategory.findByKey(getUserInput(""));
        if (category == null) {
            System.out.println("Please enter valid category");
            selectProductCategory();
        }
        return category;
    }
}
