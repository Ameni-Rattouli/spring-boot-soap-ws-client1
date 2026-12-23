//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.5 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package com.example.soap.ws.stub;

import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.example.soap.ws.stub package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {


    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.example.soap.ws.stub
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link CustomerRequest }
     * 
     * @return
     *     the new instance of {@link CustomerRequest }
     */
    public CustomerRequest createCustomerRequest() {
        return new CustomerRequest();
    }

    /**
     * Create an instance of {@link Acknowledgement }
     * 
     * @return
     *     the new instance of {@link Acknowledgement }
     */
    public Acknowledgement createAcknowledgement() {
        return new Acknowledgement();
    }

    /**
     * Create an instance of {@link LoanSimulationRequest }
     * 
     * @return
     *     the new instance of {@link LoanSimulationRequest }
     */
    public LoanSimulationRequest createLoanSimulationRequest() {
        return new LoanSimulationRequest();
    }

    /**
     * Create an instance of {@link LoanSimulationResponse }
     * 
     * @return
     *     the new instance of {@link LoanSimulationResponse }
     */
    public LoanSimulationResponse createLoanSimulationResponse() {
        return new LoanSimulationResponse();
    }

    /**
     * Create an instance of {@link Installment }
     * 
     * @return
     *     the new instance of {@link Installment }
     */
    public Installment createInstallment() {
        return new Installment();
    }

    /**
     * Create an instance of {@link LoanHistoryRequest }
     * 
     * @return
     *     the new instance of {@link LoanHistoryRequest }
     */
    public LoanHistoryRequest createLoanHistoryRequest() {
        return new LoanHistoryRequest();
    }

    /**
     * Create an instance of {@link LoanHistoryResponse }
     * 
     * @return
     *     the new instance of {@link LoanHistoryResponse }
     */
    public LoanHistoryResponse createLoanHistoryResponse() {
        return new LoanHistoryResponse();
    }

    /**
     * Create an instance of {@link HistoryRecord }
     * 
     * @return
     *     the new instance of {@link HistoryRecord }
     */
    public HistoryRecord createHistoryRecord() {
        return new HistoryRecord();
    }

    /**
     * Create an instance of {@link LoanStatsRequest }
     * 
     * @return
     *     the new instance of {@link LoanStatsRequest }
     */
    public LoanStatsRequest createLoanStatsRequest() {
        return new LoanStatsRequest();
    }

    /**
     * Create an instance of {@link LoanStatsResponse }
     * 
     * @return
     *     the new instance of {@link LoanStatsResponse }
     */
    public LoanStatsResponse createLoanStatsResponse() {
        return new LoanStatsResponse();
    }

}
