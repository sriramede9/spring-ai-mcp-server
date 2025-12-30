package com.sri.srimcpserver;

//import org.springframework.ai.tool.Tool;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Component;

@Component
public class SessionTools {

    @Tool(name = "echo", description = "Echoes back input")
    public String echo(String input) {
        return input;
    }

    @Tool(name = "reverse", description = "Reverses input string")
    public String reverse(String input) {
        return new StringBuilder(input).reverse().toString();
    }
}
