package academy.devdojo.maratonajava.javacore.ZZIjdbc.test;


import academy.devdojo.maratonajava.javacore.ZZIjdbc.domain.Producer;
import lombok.extern.log4j.Log4j2;

@Log4j2
public class ConnectionFactoryTest01 {
    public static void main(String[] args) {
        Producer producer = Producer.builder().id(1).name("MADHOUSE").build();
        //Producer producerToUpdate = Producer.builder().id(1).name("MADHOUSE").build();
        //ProducerService.save(producer);
        //ProducerService.delete(18);
        //ProducerService.update(producerToUpdate);
        //List<Producer> producers = ProducerService.findall();
        //List<Producer> producers = ProducerService.findByName("mad");
        //log.warn("Producers found '{}'",producers);
        //ProducerService.showProducerMetadata();
        //ProducerService.showDriverMetadata();
        //ProducerService.showTypeScrollWork();
        //List<Producer> producers = ProducerService.findByNameAndUpdateToUpperCase("");
        //List<Producer> producers = ProducerService.findByNameAndInsertWhenNotFound("A-1 pictures");
        //List<Producer> producers = ProducerService.findByNamePreparedStatement("bones");
        //ProducerService.updatePreparedStatement(producer);
        //List<Producer> producers = ProducerService.findByNameCallableStatament("Bo");
        //log.warn("Producers found '{}'", producers);

    }


}
