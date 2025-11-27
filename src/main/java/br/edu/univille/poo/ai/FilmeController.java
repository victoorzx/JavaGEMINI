package br.edu.univille.poo.ai;

import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class FilmeController {

    @Autowired
    private ChatModel chatModel;

    @Autowired
    private SugestaoRepository repository;

    @GetMapping("/")
    public String paginaInicial(Model model) {
        List<Sugestao> historico = repository.findAll();
        model.addAttribute("historico", historico);
        return "index";
    }

    @PostMapping("/recomendar")
    public String pedirRecomendacao(@RequestParam("genero") String genero, Model model) {

        String prompt = "Indique um filme excelente do gênero " + genero + ". " +
                "A resposta deve conter: " +
                "1. O Título do filme. " +
                "2. Uma Nota Geral (de 0 a 10) baseada na crítica popular. " +
                "3. Uma sinopse curta e envolvente." +
                "Deixe tudo em um texto fluído." +
                "Não use negrito, o nome do filme deixe todo em maiúsculo";

        String resposta = chatModel.call(prompt);

        Sugestao sugestao = new Sugestao(genero, resposta);
        repository.save(sugestao);

        return "redirect:/";
    }
}