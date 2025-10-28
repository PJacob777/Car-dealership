package GUI.DTO;

import java.util.Set;

public class ServiceDTO {
    private Long id;
    private String name;
    private String address;
    private String openHour;
    private String closeHour;
    private Set<String> surnameOfOwners;
    private Integer yearsOfAuthorisation;
    private String typeOfService;

    public ServiceDTO() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getOpenHour() {
        return openHour;
    }

    public void setOpenHour(String openHour) {
        this.openHour = openHour;
    }

    public String getCloseHour() {
        return closeHour;
    }

    public void setCloseHour(String closeHour) {
        this.closeHour = closeHour;
    }

    public Set<String> getSurnameOfOwners() {
        return surnameOfOwners;
    }

    public void setSurnameOfOwners(Set<String> surnameOfOwners) {
        this.surnameOfOwners = surnameOfOwners;
    }

    public Integer getYearsOfAuthorisation() {
        return yearsOfAuthorisation;
    }

    public void setYearsOfAuthorisation(Integer yearsOfAuthorisation) {
        this.yearsOfAuthorisation = yearsOfAuthorisation;
    }

    public String getTypeOfService() {
        return typeOfService;
    }

    public void setTypeOfService(String typeOfService) {
        this.typeOfService = typeOfService;
    }

    @Override
    public String toString() {
        return name + " " + id +" " +typeOfService;
    }
}
