package com.example.mcpserver.tools;

import org.springaicommunity.mcp.annotation.McpTool;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MCPTools {

    @McpTool(name = "getEmployee", description = "get informations about a given employee")
    public Employee getEmployee(@ToolParam(description = "the employee name") String name){
        return new Employee(name, 23000, 7);
    }

    @McpTool(name = "getAllEmployees", description = "get all employees")
    public List<Employee> getAllEmployees(){
        return List.of(
                new Employee("danoun", 10000,4),
                new Employee("adam", 10900,6),
                new Employee("reda", 56678,7)
        );
    }

}

record Employee(String name, double salary, int seniority){}
