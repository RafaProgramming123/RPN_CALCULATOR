package org.example.parser;

import org.example.commands.Command;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputParser {

    private final CommandFactory factory;

    public InputParser(CommandFactory factory) {
        this.factory = factory;
    }

    public List<Command> parseLine(String line) {
        if (line == null || line.isBlank()) {
            return List.of();
        }
        String[] parts = line.trim().split("\\s+");
        List<String> tokens = Arrays.stream(parts).map(String::trim).filter(s -> !s.isEmpty()).collect(Collectors.toList());
        List<Command> result = new ArrayList<>();
        int i = 0;
        while (i < tokens.size()) {
            String first = tokens.get(i);
            List<String> forCommand = new ArrayList<>();
            forCommand.add(first);
            if (first.equalsIgnoreCase("STO") || first.equalsIgnoreCase("RCL")) {
                i++;
                if (i < tokens.size()) {
                    forCommand.add(tokens.get(i));
                }
                i++;
            } else {
                i++;
            }
            Command cmd = factory.create(forCommand);
            if (cmd != null) {
                result.add(cmd);
            }
        }
        return result;
    }
}
