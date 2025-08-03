package academy.devdojo.maratonajava.javacore.ZZJcrud.service;

import academy.devdojo.maratonajava.javacore.ZZJcrud.domain.Anime;
import academy.devdojo.maratonajava.javacore.ZZJcrud.domain.Producer;
import academy.devdojo.maratonajava.javacore.ZZJcrud.repository.AnimeRepository;
import academy.devdojo.maratonajava.javacore.ZZJcrud.repository.ProducerRepository;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class AnimeService {
    private static final Scanner SCANNER = new Scanner(System.in);

    public static void menu(int op){

        switch (op){
            case 1 -> save();
            case 2 -> findByName();
            case 3 -> update();
            case 4 -> delete();
            default -> throw new IllegalArgumentException("Not a valid option");
        }
    }

    private static void save(){
        System.out.println("Type the name of the anime.");
        String name = SCANNER.nextLine();
        System.out.println("Type the number of the episoades.");
        int episoades = Integer.parseInt(SCANNER.nextLine());
        showProducersList();
        System.out.println("Type the id of the producer.");
        Integer producerId = Integer.parseInt(SCANNER.nextLine());

        if (name.isEmpty()){
            System.out.println("You not save anime without name");
            return;
        }

        Anime anime = Anime.builder()
                .name(name)
                .episodes(episoades)
                .producer(Producer.builder().id(producerId).build())
                .build();
        AnimeRepository.save(anime);
    }

    private static void findByName(){
        System.out.println("Type the name or empty for all.");
        String name = SCANNER.nextLine();
        List<Anime> animes = AnimeRepository.findByName(name);
        animes.forEach(a -> System.out.printf("[%d] - Name:%s Episodes:%d Producer:%s%n", a.getId(), a.getName(), a.getEpisodes(), a.getProducer().getName()));
    }

    private static void update(){
        System.out.println("Type the id of object you want update");
        Optional<Anime> animeOptional = AnimeRepository.searchById(Integer.parseInt(SCANNER.nextLine()));
        if (animeOptional.isEmpty()){
            System.out.println("Anime not found");
            return;
        }
        Anime animeFromDb = animeOptional.get();
        System.out.println("Anime found " + animeFromDb);
        System.out.println("Type new name or enter to keep the same");

        String name = SCANNER.nextLine();
        name = name.isEmpty() ? animeFromDb.getName() : name;

        System.out.println("Type new number of episodes or enter to keep the same");
        String episodesInput = SCANNER.nextLine();
        int episodes = episodesInput.isEmpty() ? animeFromDb.getEpisodes() : Integer.parseInt(episodesInput);

        showProducersList();

        System.out.println("Type new number of producer or enter to keep the same");
        String producerInput = SCANNER.nextLine();
        int producerId = producerInput.isEmpty() ? animeFromDb.getEpisodes() : Integer.parseInt(producerInput);

        Anime animeToUpdate = Anime.builder()
                .id(animeFromDb.getId())
                .name(name)
                .episodes(episodes)
                .producer(Producer.builder().id(producerId).build())
                .build();
        AnimeRepository.update(animeToUpdate);
    }


    private static void delete(){
        System.out.println("Type id of the anime you want to delete");
        int id = Integer.parseInt(SCANNER.nextLine());
        System.out.println("Are you sure? Y/N");
        String choice = SCANNER.nextLine();
        if (choice.toLowerCase().contains("s")){
            AnimeRepository.delete(id);
        }
    }

    private static void showProducersList() {
        System.out.println("You want to see the list of producers");
        System.out.println("Are you sure? Y/N");
        String choice = SCANNER.nextLine();
        if (choice.toLowerCase().contains("s")){
            ProducerService.findByNameUser();
        }
    }

}
