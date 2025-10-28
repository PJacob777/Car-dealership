package GUI.DTO;

import java.util.Set;

public class DealerDto {
    private Long id;
    private String address;
    private Set<String> brands;
    private String surnameOfOwner;

    public DealerDto() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public Set<String> getBrands() {
        return brands;
    }

    public void setBrands(Set<String> brands) {
        this.brands = brands;
    }

    public String getSurnameOfOwner() {
        return surnameOfOwner;
    }

    public void setSurnameOfOwner(String surnameOfOwner) {
        this.surnameOfOwner = surnameOfOwner;
    }

    @Override
    public String toString() {
        return "Dealer "+ surnameOfOwner + " "+ id;
    }
}
