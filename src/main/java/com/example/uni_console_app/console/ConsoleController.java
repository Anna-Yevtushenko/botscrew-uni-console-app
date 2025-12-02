package com.example.uni_console_app.console;
import com.example.uni_console_app.service.DepartmentService;
import com.example.uni_console_app.service.LectorService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

@Component
@RequiredArgsConstructor
public class ConsoleController implements CommandLineRunner {

    private final DepartmentService departmentService;
    private final LectorService lectorService;

    private final Map<String, CommandHandler> commands = new HashMap<>();

    @PostConstruct
    public void initCommands() {
        commands.put("Who is head of department", input -> {
            String name = input.replace("Who is head of department", "").trim();
            System.out.println(departmentService.getHeadOfDepartment(name));
        });

        commands.put("ShowStatistics", input -> {
            String name = input.substring(5, input.length() - 10).trim();
            System.out.println(departmentService.getDepartmentStatistics(name));
        });

        commands.put("ShowSalary", input -> {
            String name = input.replace("Show the average salary for the department ", "").trim();
            System.out.println(departmentService.getAverageSalary(name));
        });

        commands.put("ShowCount", input -> {
            String name = input.replace("Show count of employee for ", "").trim();
            System.out.println(departmentService.getEmployeeCount(name));
        });

        commands.put("Global search by", input -> {
            String template = input.replace("Global search by", "").trim();
            System.out.println(lectorService.globalSearch(template));
        });
    }

    @Override
    public void run(String... args) {

        Scanner scanner = new Scanner(System.in);
        while (true) {
            System.out.print("\nEnter your command: ");
            String input = scanner.nextLine();

            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            handleCommand(input);
        }
    }

    private void handleCommand(String input) {

        try {
            if (input.startsWith("Who is head of department")) {
                commands.get("Who is head of department").handle(input);
                return;
            }

            if (input.matches("Show .+ statistics")) {
                commands.get("ShowStatistics").handle(input);
                return;
            }

            if (input.startsWith("Show the average salary for the department ")) {
                commands.get("ShowSalary").handle(input);
                return;
            }

            if (input.startsWith("Show count of employee for ")) {
                commands.get("ShowCount").handle(input);
                return;
            }

            if (input.startsWith("Global search by")) {
                commands.get("Global search by").handle(input);
                return;
            }
            System.out.println("Unknown command");
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    @FunctionalInterface
    interface CommandHandler {
        void handle(String input);
    }
}