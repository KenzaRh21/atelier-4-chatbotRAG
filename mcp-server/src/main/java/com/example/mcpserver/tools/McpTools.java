package com.example.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpArg;
import org.springaicommunity.mcp.annotation.McpTool;

import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class McpTools {
    @McpTool(name = "getEmployee", description = "Get information about a given employee")
    public Employee getEmployee(@McpArg(description = "The employee Name") String name){
        return new Employee(name,12300,4);
    }
    @McpTool(description = "Get All Employees")
    public List<Employee> getAllEmployees(){
        return List.of(new Employee("Salma",12300,4),
                new Employee("asmae",3300,5),
                new Employee("kelly",1300,1));
    }

}
record Employee (String name , double salary , int seniority){}