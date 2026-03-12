package com.example.search;

import jakarta.enterprise.context.SessionScoped;
import jakarta.inject.Named;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@Named("searchBean")
@SessionScoped
public class SearchBean implements Serializable {

    private String keyword;
    private List<String> results;

    public void search() {
        results = new ArrayList<>();

        if (keyword != null && !keyword.isBlank()) {
            results.add("Matched result A for: " + keyword);
            results.add("Matched result B for: " + keyword);
        }
    }

    public String getKeyword() { return keyword; }
    public void setKeyword(String keyword) { this.keyword = keyword; }
    public List<String> getResults() { return results; }
    
    public String searchAndGo() {
        search(); // populate results
        return "search?faces-redirect=true";
    }

}
