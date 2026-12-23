//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.5 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package com.example.soap.ws.stub;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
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
 *         <element name="monthlyPayment" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="totalCost" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="totalInterest" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="installment" type="{http://www.example.com/soap/ws/loanEligibility}Installment" maxOccurs="unbounded"/>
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
    "monthlyPayment",
    "totalCost",
    "totalInterest",
    "installment"
})
@XmlRootElement(name = "LoanSimulationResponse")
public class LoanSimulationResponse {

    protected double monthlyPayment;
    protected double totalCost;
    protected double totalInterest;
    @XmlElement(required = true)
    protected List<Installment> installment;

    /**
     * Obtient la valeur de la propriété monthlyPayment.
     * 
     */
    public double getMonthlyPayment() {
        return monthlyPayment;
    }

    /**
     * Définit la valeur de la propriété monthlyPayment.
     * 
     */
    public void setMonthlyPayment(double value) {
        this.monthlyPayment = value;
    }

    /**
     * Obtient la valeur de la propriété totalCost.
     * 
     */
    public double getTotalCost() {
        return totalCost;
    }

    /**
     * Définit la valeur de la propriété totalCost.
     * 
     */
    public void setTotalCost(double value) {
        this.totalCost = value;
    }

    /**
     * Obtient la valeur de la propriété totalInterest.
     * 
     */
    public double getTotalInterest() {
        return totalInterest;
    }

    /**
     * Définit la valeur de la propriété totalInterest.
     * 
     */
    public void setTotalInterest(double value) {
        this.totalInterest = value;
    }

    /**
     * Gets the value of the installment property.
     * 
     * <p>This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the JAXB object.
     * This is why there is not a <CODE>set</CODE> method for the installment property.</p>
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * </p>
     * <pre>
     * getInstallment().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link Installment }
     * </p>
     * 
     * 
     * @return
     *     The value of the installment property.
     */
    public List<Installment> getInstallment() {
        if (installment == null) {
            installment = new ArrayList<>();
        }
        return this.installment;
    }

}
