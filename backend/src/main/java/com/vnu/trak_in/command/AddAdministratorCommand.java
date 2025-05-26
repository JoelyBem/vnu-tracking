package com.vnu.trak_in.command;

import com.vnu.trak_in.administration.usecase.addadministrator.Command;
import com.vnu.trak_in.administration.usecase.addadministrator.Handler;
import com.vnu.trak_in.user.entity.Sex;
import org.springframework.shell.standard.ShellComponent;
import org.springframework.shell.standard.ShellMethod;

import java.util.Scanner;

@ShellComponent
final public class AddAdministratorCommand {
    private final Handler addAdministratorHandler;

    public AddAdministratorCommand(Handler addAdministratorHandler) {
        this.addAdministratorHandler = addAdministratorHandler;
    }

    @ShellMethod(key = "add-administrator")
    public String addAdministrator()
    {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Enter le prenom:");
        String firstName = scanner.nextLine();

        System.out.println("Entrer le nom de famille:");
        String lastName = scanner.nextLine();

        System.out.println("Entrer le nom d'utilisateur:");
        String username = scanner.nextLine();

        System.out.println("Enter le sex:");
        Sex sex = Sex.valueOf(scanner.nextLine().toUpperCase());

        System.out.println("Enter le numero d'identification:");
        Integer identification = Integer.parseInt(scanner.nextLine());

        System.out.println("Enter password:");
        String password = scanner.nextLine();

        this.addAdministratorHandler.handle(new Command(firstName, lastName, username, sex, identification, password));

        return String.format("Administrator %s added successfully", identification);
    }
}
