package com.emanuel.streaming.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.LocalDate;

import com.emanuel.streaming.repository.UsuarioRepository;
import com.emanuel.streaming.repository.PerfilRepository;
import com.emanuel.streaming.repository.CategoriaRepository;
import com.emanuel.streaming.repository.VideoRepository;
import com.emanuel.streaming.repository.AvaliacaoRepository;
import com.emanuel.streaming.repository.VisualizacaoRepository;
import com.emanuel.streaming.entity.Avaliacao;
import com.emanuel.streaming.entity.Categoria;
import com.emanuel.streaming.entity.Perfil;
import com.emanuel.streaming.entity.Usuario;
import com.emanuel.streaming.entity.Video;
import com.emanuel.streaming.entity.Visualizacao;


@Component
public class DatabaseSeeder implements CommandLineRunner {

    private final UsuarioRepository usuarioRepo;
    private final PerfilRepository perfilRepo;
    private final CategoriaRepository categoriaRepo;
    private final VideoRepository videoRepo;
    private final AvaliacaoRepository avaliacaoRepo;
    private final VisualizacaoRepository visualizacaoRepo;

    public DatabaseSeeder(UsuarioRepository usuarioRepo,
                          PerfilRepository perfilRepo,
                          CategoriaRepository categoriaRepo,
                          VideoRepository videoRepo,
                          AvaliacaoRepository avaliacaoRepo,
                          VisualizacaoRepository visualizacaoRepo) {
        this.usuarioRepo = usuarioRepo;
        this.perfilRepo = perfilRepo;
        this.categoriaRepo = categoriaRepo;
        this.videoRepo = videoRepo;
        this.avaliacaoRepo = avaliacaoRepo;
        this.visualizacaoRepo = visualizacaoRepo;
    }

    @Override
    public void run(String... args) throws Exception {

        // Limpar o banco antes de popular
        visualizacaoRepo.deleteAll();
        avaliacaoRepo.deleteAll();
        perfilRepo.deleteAll();
        usuarioRepo.deleteAll();
        videoRepo.deleteAll();
        categoriaRepo.deleteAll();

        // Categorias
        Categoria acao = new Categoria();
        acao.setNome("Ação");

        Categoria comedia = new Categoria();
        comedia.setNome("Comédia");

        Categoria drama = new Categoria();
        drama.setNome("Drama");

        Categoria romance = new Categoria();
        romance.setNome("Tomance");

        Categoria terror = new Categoria();
        terror.setNome("Terror");

        Categoria infantil = new Categoria();
        infantil.setNome("Infantil");
        

        //Categorias salvadas no repositorio
        categoriaRepo.save(infantil);
        categoriaRepo.save(terror);
        categoriaRepo.save(romance);
        categoriaRepo.save(drama);
        categoriaRepo.save(acao);
        categoriaRepo.save(comedia);

        // Usuários 
        Usuario joao = new Usuario();
        joao.setNome("João");
        joao.setEmail("joao@email.com");
        joao.setSenha("123456");
        joao.setDataCadastro(LocalDate.now());

        Usuario max = new Usuario();
        max.setNome("TintoMax");
        max.setEmail("max@email.com");
        max.setSenha("98765");
        max.setDataCadastro(LocalDate.now());

        Usuario leonardo = new Usuario();
        leonardo.setNome("Leomatias");
        leonardo.setEmail("leozin@email.com");
        leonardo.setSenha("696969");
        leonardo.setDataCadastro(LocalDate.now());

        usuarioRepo.save(joao);
        usuarioRepo.save(max);
        usuarioRepo.save(leonardo);

        // Perfis
        Perfil perfilJoao = new Perfil();
        perfilJoao.setNomePerfil("João Principal");
        perfilJoao.setUsuario(joao);

        Perfil perfilMax = new Perfil();
        perfilMax.setNomePerfil("TintoMan");
        perfilMax.setUsuario(max);

        Perfil perfilLeo = new Perfil();
        perfilLeo.setNomePerfil("Leo Rei Delas");
        perfilLeo.setUsuario(leonardo);

        perfilRepo.save(perfilLeo);
        perfilRepo.save(perfilJoao);
        perfilRepo.save(perfilMax);

        // Vídeos
        Video video1 = new Video();
        video1.setTitulo("Missao Impossível");
        video1.setDescricao("Filme de ação cheio de adrenalina");
        video1.setDuracao(120);
        video1.setCategoria(acao);
        videoRepo.save(video1);

        Video video2 = new Video();
        video2.setTitulo("O Grande Riso");
        video2.setDescricao("Comédia divertida para toda a família");
        video2.setDuracao(90);
        video2.setCategoria(comedia);
        videoRepo.save(video2);

        Video video3 = new Video();
        video3.setTitulo("Corinhians vs Chelsea 2012");
        video3.setDescricao("O grande final");
        video3.setDuracao(120);
        video3.setCategoria(acao);
        videoRepo.save(video3);

        Video video4 = new Video();
        video4.setTitulo("Loud vs Fnatic");
        video4.setDescricao("A fatalidade da virada do 11 a 3");
        video4.setDuracao(80);
        video4.setCategoria(drama);
        videoRepo.save(video4);

        Video video5 = new Video();
        video5.setTitulo("Monstros vs aliens");
        video5.setDescricao("Mulher gigante");
        video5.setDuracao(80);
        video5.setCategoria(infantil);
        videoRepo.save(video5);
        
        Video video6 = new Video();
        video6.setTitulo("As tranças de um careca");
        video6.setDescricao("Perdeu tudo o que tinha");
        video6.setDuracao(180);
        video6.setCategoria(terror);
        videoRepo.save(video6);
        
        Video video7 = new Video();
        video7.setTitulo("Aspas history");
        video7.setDescricao("A historia da ascencao do gigante");
        video7.setDuracao(240);
        video7.setCategoria(acao);
        videoRepo.save(video7);

        Video video8 = new Video();
        video8.setTitulo("TintoMax o Filme");
        video8.setDescricao("Um lugar onde ninguem saira do mesmo jeito");
        video8.setDuracao(69);
        video8.setCategoria(terror);
        videoRepo.save(video8);

        Video video9 = new Video();
        video9.setTitulo("Didi quer ser criança");
        video9.setDescricao("Um senhor de idade, que sonha em ser crianca");
        video9.setDuracao(120);
        video9.setCategoria(comedia);
        videoRepo.save(video9);

        Video video10 = new Video();
        video10.setTitulo("JoinvilleProtege");
        video10.setDescricao("Em um mundo de caos e confusao, existe o joinville protege");
        video10.setDuracao(180);
        video10.setCategoria(infantil);
        videoRepo.save(video10);

        Video video11 = new Video();
        video11.setTitulo("As aventuras de python");
        video11.setDescricao("Um mundo repleto de códigos");
        video11.setDuracao(404);
        video11.setCategoria(acao);
        videoRepo.save(video11);

        Video video12 = new Video();
        video12.setTitulo("Madagascar 5");
        video12.setDescricao("I like move it move it");
        video12.setDuracao(86);
        video12.setCategoria(infantil);
        videoRepo.save(video12);

        Video video13 = new Video();
        video13.setTitulo("The shark");
        video13.setDescricao("1 bala, um sonho");
        video13.setDuracao(100);
        video13.setCategoria(drama);
        videoRepo.save(video13);

        Video video14 = new Video();
        video14.setTitulo("1 Homem vs 100 gorilas");
        video14.setDescricao("Quem será que vence???");
        video14.setDuracao(2);
        video14.setCategoria(terror);
        videoRepo.save(video14);

        Video video15 = new Video();
        video15.setTitulo("Tutorial de dowload de memoria ram");
        video15.setDescricao("Siga para mais dicas");
        video15.setDuracao(20);
        video15.setCategoria(acao);
        videoRepo.save(video15);

        Video video16 = new Video();
        video16.setTitulo("Barbie e a princesa sereia");
        video16.setDescricao("A historia de uma linda princesa");
        video16.setDuracao(73);
        video16.setCategoria(infantil);
        videoRepo.save(video16);

        Video video17 = new Video();
        video17.setTitulo("Ayrton senna, a lenda");
        video17.setDescricao("A historia do maior piloto de todos os tempos");
        video17.setDuracao(86);
        video17.setCategoria(drama);
        videoRepo.save(video17);

        Video video18 = new Video();
        video18.setTitulo("A volta dos que não foram");
        video18.setDescricao("O retorno");
        video18.setDuracao(69);
        video18.setCategoria(drama);
        videoRepo.save(video18);

        Video video19 = new Video();
        video19.setTitulo("Pegadinhas silvio santos");
        video19.setDescricao("Muitas risadas");
        video19.setDuracao(93);
        video19.setCategoria(comedia);
        videoRepo.save(video19);

        Video video20 = new Video();
        video20.setTitulo("Stand up renato albino");
        video20.setDescricao("Melhor show de toda a américa latina");
        video20.setDuracao(60);
        video20.setCategoria(comedia);
        videoRepo.save(video20);

        // Avaliações
        Avaliacao avaliacao1 = new Avaliacao();
        avaliacao1.setPerfil(perfilJoao);
        avaliacao1.setVideo(video1);
        avaliacao1.setNota(5);
        avaliacao1.setComentario("Muito emocionante!");
        avaliacaoRepo.save(avaliacao1);

        Avaliacao avaliacao2 = new Avaliacao();
        avaliacao2.setPerfil(perfilMax);
        avaliacao2.setVideo(video2);
        avaliacao2.setNota(4);
        avaliacao2.setComentario("Rendeu boas risadas!");
        avaliacaoRepo.save(avaliacao2);

        Avaliacao avaliacao3 = new Avaliacao();
        avaliacao3.setPerfil(perfilMax);
        avaliacao3.setVideo(video3);
        avaliacao3.setNota(10);
        avaliacao3.setComentario("Inacreditável...");
        avaliacaoRepo.save(avaliacao3);

        // --- Visualizações ---
        Visualizacao vis1 = new Visualizacao();
        vis1.setPerfil(perfilJoao);
        vis1.setVideo(video1);
        vis1.setDataHora(LocalDateTime.now());
        vis1.setProgresso(100);
        visualizacaoRepo.save(vis1);

        // Max assiste vários vídeos -> ele será o usuário que mais assistiu
        Visualizacao vis2 = new Visualizacao();
        vis2.setPerfil(perfilMax);
        vis2.setVideo(video2);
        vis2.setDataHora(LocalDateTime.now());
        vis2.setProgresso(100);
        visualizacaoRepo.save(vis2);

        Visualizacao vis3 = new Visualizacao();
        vis3.setPerfil(perfilMax);
        vis3.setVideo(video3);
        vis3.setDataHora(LocalDateTime.now());
        vis3.setProgresso(100);
        visualizacaoRepo.save(vis3);

        Visualizacao vis4 = new Visualizacao();
        vis4.setPerfil(perfilMax);
        vis4.setVideo(video4);
        vis4.setDataHora(LocalDateTime.now());
        vis4.setProgresso(100);
        visualizacaoRepo.save(vis4);

        Visualizacao vis5 = new Visualizacao();
        vis5.setPerfil(perfilMax);
        vis5.setVideo(video5);
        vis5.setDataHora(LocalDateTime.now());
        vis5.setProgresso(100);
        visualizacaoRepo.save(vis5);

        Visualizacao vis6 = new Visualizacao();
        vis6.setPerfil(perfilMax);
        vis6.setVideo(video6);
        vis6.setDataHora(LocalDateTime.now());
        vis6.setProgresso(100);
        visualizacaoRepo.save(vis6);

        System.out.println("Banco populado com sucesso :D");

       
        //Consultas

        // Buscar vídeos pelo título "Missão"
        System.out.println("\n--- Vídeos contendo 'Missao' ---");
        videoRepo.findByTituloContainingIgnoreCaseOrderByTituloAsc("Missao")
                 .forEach(v -> System.out.println(v.getTitulo()));

        // Todos os vídeos de uma categoria, ordenados pelo título (ex.: Ação)
        System.out.println("\n--- Vídeos da categoria Açao ---");
        videoRepo.findByCategoria_NomeIgnoreCaseOrderByTituloAsc("Ação")
                 .forEach(v -> System.out.println(v.getTitulo()));

        // Top 10 vídeos mais bem avaliados
        System.out.println("\n--- Top 10 vídeos mais bem avaliados ---");
        avaliacaoRepo.findTop10VideosByAverageRating(PageRequest.of(0,10))
                      .forEach(v -> System.out.println(v.getTitulo()));

        // Top 10 vídeos mais assistidos
        System.out.println("\n--- Top 10 vídeos mais assistidos ---");
        visualizacaoRepo.findTop10MostViewedVideos(PageRequest.of(0,10))
                        .forEach(v -> System.out.println(v.getTitulo()));

        // Usuário que mais assistiu vídeos
        System.out.println("\n--- Usuário que mais assistiu vídeos ---");
        visualizacaoRepo.findTopUsersByViews(PageRequest.of(0,1))
                        .forEach(p -> System.out.println(p.getNomePerfil()));
    }
};
    
