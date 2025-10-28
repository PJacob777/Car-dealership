package GUI;

import GUI.DTO.DealerDto;
import GUI.DTO.ServiceDTO;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Collections;
import java.util.List;

public class JMyFrame extends JFrame {
    private JPanel servcePanel;
    private JComboBox<DealerDto> dealerComboBox;
    private JComboBox<ServiceDTO> serviceComboBox;
    private JPanel dealersViewPanel;
    private JPanel serviceViewPanel;
    private JButton showButton;
    private JButton createButton;
    private JPanel mainPanel;
    private JLabel dealerAssText;
    private JLabel assServiceLabel;
    private JPanel displayServices;
    private JPanel displayDealers;

    private final HttpClient httpClient = HttpClient.newHttpClient();
    private final ObjectMapper objectMapper = new ObjectMapper();
    private List<DealerDto> dealers;
    private List<ServiceDTO> services;
    private DefaultListModel<DealerDto> dealerListModel = new DefaultListModel<>();
    private JList<DealerDto> dealerList = new JList<>(dealerListModel);
    private DefaultListModel<ServiceDTO> serviceListModel = new DefaultListModel<>();
    private JList<ServiceDTO> serviceList = new JList<>(serviceListModel);

    public JMyFrame() throws HeadlessException {
        this.setVisible(true);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.setSize(800, 600);
        this.add(mainPanel);
        displayServices.setLayout(new BorderLayout());
        displayServices.add(new JScrollPane(serviceList), BorderLayout.CENTER);
        displayDealers.setLayout(new BorderLayout());
        displayDealers.add(new JScrollPane(dealerList), BorderLayout.CENTER);
        showButton.addActionListener(e -> {
            System.out.println("Showing clicked");
            try {
                showAssociations();
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
        });
        createButton.addActionListener(e -> {
            DealerDto dealerDto = (DealerDto) dealerComboBox.getSelectedItem();
            ServiceDTO serviceDto = (ServiceDTO) serviceComboBox.getSelectedItem();
            try {
                createAssosiation(dealerDto.getId(),serviceDto.getId());
                JOptionPane.showMessageDialog(this, "Successfully created assocation");
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            } catch (InterruptedException ex) {
                throw new RuntimeException(ex);
            }
            System.out.println("Creating clicked");
        });
        try {
            loadDealers();
            loadServices();
        } catch (IOException e) {
            e.printStackTrace();
        } catch (InterruptedException e) {
           e.printStackTrace();
        }
        System.out.println(dealers);
        System.out.println(services);
        fillDealerComboBox();
        fillServiceComboBox();
    }
    private void loadDealers() throws IOException, InterruptedException {
        String url = "http://localhost:8080/dealer/all";
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
        if(response.statusCode() == 200) {
            dealers = objectMapper.readValue(response.body(), new TypeReference<List<DealerDto>>() {
            });
        }
        else {
            throw new IOException(response.statusCode() + " " + response.body());
        }
    }
    private void loadServices() throws IOException, InterruptedException {
        String url = "http://localhost:8080/service/all";
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> response = httpClient.send(httpRequest, HttpResponse.BodyHandlers.ofString());
        if(response.statusCode() == 200) {
            services = objectMapper.readValue(
                    response.body(),
                    new TypeReference<List<ServiceDTO>>() {}
            );
        }else {
            throw new IOException(response.statusCode() + " " + response.body());
        }
    }
    private void fillDealerComboBox() {
        DefaultComboBoxModel comboBoxModel = new DefaultComboBoxModel<>();
        for (DealerDto dealer : dealers) {
            comboBoxModel.addElement(dealer);
        }
        dealerComboBox.setModel(comboBoxModel);
        if(!dealers.isEmpty()){
            dealerComboBox.setSelectedIndex(0);
        }
    }
    private void fillServiceComboBox() {
        DefaultComboBoxModel comboBoxModel = new DefaultComboBoxModel<>();
        for (ServiceDTO service : services) {
            comboBoxModel.addElement(service);
        }
        serviceComboBox.setModel(comboBoxModel);
        if(!services.isEmpty()){
            serviceComboBox.setSelectedIndex(0);
        }
    }
    private void showAssociations() throws IOException, InterruptedException {
        serviceListModel.clear();
        dealerListModel.clear();
        DealerDto selectedDealer = (DealerDto) dealerComboBox.getSelectedItem();
        ServiceDTO selectedService = (ServiceDTO) serviceComboBox.getSelectedItem();
        if(selectedDealer!=null){
            List<ServiceDTO> serviceFromDealer = getServicesFromDealer(selectedDealer.getId());
            serviceFromDealer.forEach(serviceListModel::addElement);
        }
        if(selectedService!=null){
            List<DealerDto> dealerFromService = getDealersFromService(selectedService.getId());
            dealerFromService.forEach(dealerListModel::addElement);
        }

    }

    private List<DealerDto> getDealersFromService(Long id) throws IOException, InterruptedException {
        String url = String.format("http://localhost:8080/service/dealers/%d", id);
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> httpResponse = httpClient.send(httpRequest,HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() == 200) {
            return objectMapper.readValue(
                    httpResponse.body(),
                    new TypeReference<List<DealerDto>>() {}
            );
        }else {
            return Collections.emptyList();
        }
    }
    private List<ServiceDTO> getServicesFromDealer(Long id) throws IOException, InterruptedException {
        String url = String.format("http://localhost:8080/dealer/%d/services", id);
        HttpRequest httpRequest = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .GET()
                .build();
        HttpResponse<String> httpResponse = httpClient.send(httpRequest,HttpResponse.BodyHandlers.ofString());
        if(httpResponse.statusCode() == 200) {
            return objectMapper.readValue(
                    httpResponse.body(),
                    new TypeReference<List<ServiceDTO>>() {}
            );
        }else {
            return Collections.emptyList();
        }
    }
    private void createAssosiation(Long dealerId, Long serviceId) throws IOException, InterruptedException {
        String url = "http://localhost:8080/ass/dealer/" + dealerId + "/service/" + serviceId;
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .POST(HttpRequest.BodyPublishers.noBody())
                .build();
        HttpResponse<String> response = httpClient.send(request,HttpResponse.BodyHandlers.ofString());
        if(response.statusCode() != 204) {
            throw new IOException(response.statusCode() + " " + response.body());
        }
    }
}
