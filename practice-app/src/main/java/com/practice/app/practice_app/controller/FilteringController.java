package com.practice.app.practice_app.controller;


import com.fasterxml.jackson.annotation.JsonView;
import com.practice.app.practice_app.filtering.DynamicFilterExModel;
import com.practice.app.practice_app.filtering.FilterExModel;
import com.practice.app.practice_app.filtering.View;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@RestController
public class FilteringController {

    @GetMapping("/static-filter")
    public FilterExModel getfilteredData() {
        FilterExModel model = new FilterExModel("Field1", "Field2", "field3");
        return model;
    }

    @GetMapping("/static-filter-list")
    public List<FilterExModel> getfilteredDataList() {
        FilterExModel model = new FilterExModel("Field1", "Field2", "field3");
        List<FilterExModel> modelList = Arrays.asList(new FilterExModel("Field1", "Field2", "field3"),
                new FilterExModel("Field4", "Field5", "field6"),
                new FilterExModel("Field7", "Field8", "field9"));

        return modelList;
    }

    @GetMapping("/dynamic-filter-view")
    @JsonView(View.view1.class)
    public DynamicFilterExModel getDynamiocfilteredData() {
        DynamicFilterExModel model = new DynamicFilterExModel("Field1", "Field2", "field3");
        return model;
    }

    @GetMapping("/dynamic-filter-list")
    @JsonView(View.view2.class)
    public List<DynamicFilterExModel> getDynamicfilteredDataList() {
        DynamicFilterExModel model = new DynamicFilterExModel("Field1", "Field2", "field3");
        List<DynamicFilterExModel> modelList = Arrays.asList(new DynamicFilterExModel("Field1", "Field2", "field3"),
                new DynamicFilterExModel("Field4", "Field5", "field6"),
                new DynamicFilterExModel("Field7", "Field8", "field9"));

        return modelList;
    }

}
