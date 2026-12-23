/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package com.example.soap.ws;

import com.example.soap.ws.stub.LoanSimulationResponse;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/loans")
public class LoanController {

    @Autowired
    private SoapClient soapClient;

    @GetMapping("/simulate")
    public LoanSimulationResponse simulateLoan(
            @RequestParam double amount,
            @RequestParam double annualRatePercent,
            @RequestParam int durationMonths) {

        return soapClient.simulateLoan(
                amount,
                annualRatePercent,
                durationMonths
        );
    }
}
