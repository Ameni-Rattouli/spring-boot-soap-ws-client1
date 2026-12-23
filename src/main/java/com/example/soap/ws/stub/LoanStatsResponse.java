//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.5 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package com.example.soap.ws.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour anonymous complex type.</p>
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.</p>
 * 
 * <pre>{@code
 * <complexType>
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="totalRequests" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="approved" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="rejected" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="approvalRate" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="totalApprovedAmount" type="{http://www.w3.org/2001/XMLSchema}long"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = {
    "totalRequests",
    "approved",
    "rejected",
    "approvalRate",
    "totalApprovedAmount"
})
@XmlRootElement(name = "LoanStatsResponse")
public class LoanStatsResponse {

    protected int totalRequests;
    protected int approved;
    protected int rejected;
    protected double approvalRate;
    protected long totalApprovedAmount;

    /**
     * Obtient la valeur de la propriété totalRequests.
     * 
     */
    public int getTotalRequests() {
        return totalRequests;
    }

    /**
     * Définit la valeur de la propriété totalRequests.
     * 
     */
    public void setTotalRequests(int value) {
        this.totalRequests = value;
    }

    /**
     * Obtient la valeur de la propriété approved.
     * 
     */
    public int getApproved() {
        return approved;
    }

    /**
     * Définit la valeur de la propriété approved.
     * 
     */
    public void setApproved(int value) {
        this.approved = value;
    }

    /**
     * Obtient la valeur de la propriété rejected.
     * 
     */
    public int getRejected() {
        return rejected;
    }

    /**
     * Définit la valeur de la propriété rejected.
     * 
     */
    public void setRejected(int value) {
        this.rejected = value;
    }

    /**
     * Obtient la valeur de la propriété approvalRate.
     * 
     */
    public double getApprovalRate() {
        return approvalRate;
    }

    /**
     * Définit la valeur de la propriété approvalRate.
     * 
     */
    public void setApprovalRate(double value) {
        this.approvalRate = value;
    }

    /**
     * Obtient la valeur de la propriété totalApprovedAmount.
     * 
     */
    public long getTotalApprovedAmount() {
        return totalApprovedAmount;
    }

    /**
     * Définit la valeur de la propriété totalApprovedAmount.
     * 
     */
    public void setTotalApprovedAmount(long value) {
        this.totalApprovedAmount = value;
    }

}
