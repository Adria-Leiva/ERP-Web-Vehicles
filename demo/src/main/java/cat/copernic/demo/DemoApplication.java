package cat.copernic.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import cat.copernic.demo.entities.Agent;
import cat.copernic.demo.service.AgentService;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    public CommandLineRunner run(AgentService agentService) {
        return args -> {
            Agent agent = new Agent();
            agent.setDNI("12345274A");
            agent.setNom("Juanito");
            agent.setEmail("jun@email.com");
            agent.setPassword("1345678Ammm");
            agent.setRolAgent(Agent.RolAgent.ADMIN);

            agentService.saveAgent(agent);
        };
    }
}
