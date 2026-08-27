package product;

public class ReportData {
    private Integer totalCount;
    private Double productValue;
    private Integer averageProductValue;

    public Integer getTotalCount() {
        return totalCount;
    }

    public void setTotalCount(Integer totalCount) {
        this.totalCount = totalCount;
    }

    public Double getProductValue() {
        return productValue;
    }

    public void setProductValue(double productValue) {
        this.productValue = productValue;
    }

    public Integer getAverageProductValue() {
        return averageProductValue;
    }

    public void setAverageProductValue(Integer averageProductValue) {
        this.averageProductValue = averageProductValue;
    }
}
