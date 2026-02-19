package com.example.jsf.beans;

import jakarta.enterprise.context.RequestScoped;
import jakarta.faces.annotation.View;
import jakarta.faces.view.ViewScoped;
import jakarta.inject.Named;
import jakarta.validation.constraints.NotEmpty;
import java.io.Serializable;
import java.util.List;

/**
 * Managed Bean de exemplo usando CDI e Bean Validation
 */
@Named
@ViewScoped
public class HelloBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @NotEmpty(message = "Nome não pode estar vazio")
    private String name;

    private String message;

    private List<Person> items; // Exemplo de lista para demonstrar dataTable


    
    public List<Person> getItems() {
        return items;
    }

    public void setItems(List<Person> items) {
        this.items = items;
    }

    public HelloBean() {
        this.items = List.of(
            new Person("Alice", 30),
            new Person("Bob", 25),
            new Person("Charlie", 35)
        );
    }

    /**
     * Método de ação chamado ao submeter o formulário
     */
    public void submit() {
        if (name != null && !name.trim().isEmpty()) {
            message = "[Olá], tudo bem..., " + name + "! Bem-vindo à aplicação JSF 4 + PrimeFaces!";
        }
    }

    // Getters e Setters

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
