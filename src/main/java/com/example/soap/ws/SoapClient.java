/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.soap.ws;

import com.example.soap.ws.stub.LoanSimulationRequest;
import com.example.soap.ws.stub.LoanSimulationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

@Service
public class SoapClient {

    @Autowired
    private WebServiceTemplate webServiceTemplate;

    public LoanSimulationResponse simulateLoan(
            double amount,
            double annualRatePercent,
            int durationMonths) {

        // Création de la requête SOAP
        LoanSimulationRequest request = new LoanSimulationRequest();

        request.setAmount(amount);
        request.setAnnualRatePercent(annualRatePercent);
        request.setDurationMonths(durationMonths);

        // Appel du Provider SOAP
        LoanSimulationResponse response =
                (LoanSimulationResponse) webServiceTemplate.marshalSendAndReceive(
                        "http://localhost:8081/ws",
                        request
                );

        return response;
    }
}
