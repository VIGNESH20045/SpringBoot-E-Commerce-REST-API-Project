package E_Commerce.Dto;

public class ProductImageDto {
    private String url;

    public String geString(){
        return url;
    }
    public void setUrl(String url){
        this.url = url;
    }
    public ProductImageDto(String url){
        super();
        this.url = url;
    }
    public ProductImageDto() {
        //TODO Auto-generated constructor stub
    }
}
