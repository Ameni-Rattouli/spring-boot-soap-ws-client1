//
// Ce fichier a été généré par Eclipse Implementation of JAXB, v4.0.5 
// Voir https://eclipse-ee4j.github.io/jaxb-ri 
// Toute modification apportée à ce fichier sera perdue lors de la recompilation du schéma source. 
//


package com.example.soap.ws.stub;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java pour Installment complex type.</p>
 * 
 * <p>Le fragment de schéma suivant indique le contenu attendu figurant dans cette classe.</p>
 * 
 * <pre>{@code
 * <complexType name="Installment">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="number" type="{http://www.w3.org/2001/XMLSchema}int"/>
 *         <element name="payment" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="principal" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="interest" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *         <element name="remaining" type="{http://www.w3.org/2001/XMLSchema}double"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "Installment", propOrder = {
    "number",
    "payment",
    "principal",
    "interest",
    "remaining"
})
public class Installment {

    protected int number;
    protected double payment;
    protected double principal;
    protected double interest;
    protected double remaining;

    /**
     * Obtient la valeur de la propriété number.
     * 
     */
    public int getNumber() {
        return number;
    }

    /**
     * Définit la valeur de la propriété number.
     * 
     */
    public void setNumber(int value) {
        this.number = value;
    }

    /**
     * Obtient la valeur de la propriété payment.
     * 
     */
    public double getPayment() {
        return payment;
    }

    /**
     * Définit la valeur de la propriété payment.
     * 
     */
    public void setPayment(double value) {
        this.payment = value;
    }

    /**
     * Obtient la valeur de la propriété principal.
     * 
     */
    public double getPrincipal() {
        return principal;
    }

    /**
     * Définit la valeur de la propriété principal.
     * 
     */
    public void setPrincipal(double value) {
        this.principal = value;
    }

    /**
     * Obtient la valeur de la propriété interest.
     * 
     */
    public double getInterest() {
        return interest;
    }

    /**
     * Définit la valeur de la propriété interest.
     * 
     */
    public void setInterest(double value) {
        this.interest = value;
    }

    /**
     * Obtient la valeur de la propriété remaining.
     * 
     */
    public double getRemaining() {
        return remaining;
    }

    /**
     * Définit la valeur de la propriété remaining.
     * 
     */
    public void setRemaining(double value) {
        this.remaining = value;
    }

}
