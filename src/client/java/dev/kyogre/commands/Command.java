package dev.kyogre.commands;

import java.util.List;

public interface Command {

    String getName();

    String getDescription();

    List<String> getAliases();

    void execute(String[] args);
}