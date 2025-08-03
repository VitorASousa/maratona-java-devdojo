package academy.devdojo.maratonajava.javacore.ZZJcrud.service;

import academy.devdojo.maratonajava.javacore.ZZJcrud.domain.Producer;
import academy.devdojo.maratonajava.javacore.ZZJcrud.repository.ProducerRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class ProducerService {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void menu(int op){
        switch (op){
            case 1 -> save();
            case 2 -> findByNameUser();
            case 3 -> update();
            case 4 -> delete();
            default -> throw new IllegalArgumentException("Not a valid option");
        }
    }

    private static void save(){
        System.out.println("Type the name of the producer.");
        String name = SCANNER.nextLine();
        if (name.isEmpty()){
            System.out.println("You not save producer without name");
            return;
        }
        Producer producer = Producer.builder()
                .name(name)
                .build();
        ProducerRepository.save(producer);
    }

    protected static void findByNameUser(){
        System.out.println("Type the name or empty for all.");
        String name = SCANNER.nextLine();
        List<Producer> producers = ProducerRepository.findByName(name);
        producers.forEach(p -> System.out.printf("[%d] - %s%n", p.getId(), p.getName()));
    }

    private static void update(){
        System.out.println("Type the id of object you want update");
        Optional<Producer> producerOptional = ProducerRepository.searchById(Integer.parseInt(SCANNER.nextLine()));
        if (producerOptional.isEmpty()){
            System.out.println("Producer not found");
            return;
        }
        Producer producerFromDb = producerOptional.get();
        System.out.println("Producer found " + producerFromDb);
        System.out.println("Type new name or enter to keep the same");
        String name = SCANNER.nextLine();
        name = name.isEmpty() ? producerFromDb.getName() : name;

        Producer producerToUpdate = Producer.builder()
                .id(producerFromDb.getId())
                .name(name)
                .build();
        ProducerRepository.update(producerToUpdate);
    }

    private static void delete(){
        System.out.println("Type id of the producer you want to delete");
        int id = Integer.parseInt(SCANNER.nextLine());
        System.out.println("Are you sure? Y/N");
        String choice = SCANNER.nextLine();
        if (choice.toLowerCase().contains("s")){
            ProducerRepository.delete(id);
        }
    }
}
