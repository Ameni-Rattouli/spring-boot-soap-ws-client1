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
 *         <element name="amount" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="annualRatePercent" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="durationMonths" type="{http://www.w3.org/2001/XMLSchema}int"/>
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
    "amount",
    "annualRatePercent",
    "durationMonths"
})
@XmlRootElement(name = "LoanSimulationRequest")
public class LoanSimulationRequest {

    protected double amount;
    protected double annualRatePercent;
    protected int durationMonths;

    /**
     * Obtient la valeur de la propriété amount.
     * 
     */
    public double getAmount() {
        return amount;
    }

    /**
     * Définit la valeur de la propriété amount.
     * 
     */
    public void setAmount(double value) {
        this.amount = value;
    }

    /**
     * Obtient la valeur de la propriété annualRatePercent.
     * 
     */
    public double getAnnualRatePercent() {
        return annualRatePercent;
    }

    /**
     * Définit la valeur de la propriété annualRatePercent.
     * 
     */
    public void setAnnualRatePercent(double value) {
        this.annualRatePercent = value;
    }

    /**
     * Obtient la valeur de la propriété durationMonths.
     * 
     */
    public int getDurationMonths() {
        return durationMonths;
    }

    /**
     * Définit la valeur de la propriété durationMonths.
     * 
     */
    public void setDurationMonths(int value) {
        this.durationMonths = value;
    }

}
