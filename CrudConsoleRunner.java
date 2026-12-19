package com.ifba.mariatech;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.ifba.mariatech.Repository.AdministradorRepository;
import com.ifba.mariatech.Repository.AgenteRepository;
import com.ifba.mariatech.Repository.AgressorRepository;
import com.ifba.mariatech.Repository.AlertaRepository;
import com.ifba.mariatech.Repository.DenunciaRepository;
import com.ifba.mariatech.Repository.MedidaProtetivaRepository;
import com.ifba.mariatech.Repository.OcorrenciaRepository;
import com.ifba.mariatech.Repository.PessoaRepository;
import com.ifba.mariatech.Repository.RelatorioRepository;
import com.ifba.mariatech.Repository.RondaRepository;
import com.ifba.mariatech.Repository.SupervisorRepository;
import com.ifba.mariatech.Repository.VitimaRepository;
import com.ifba.mariatech.model.Administrador;
import com.ifba.mariatech.model.Agente;
import com.ifba.mariatech.model.Agressor;
import com.ifba.mariatech.model.Alerta;
import com.ifba.mariatech.model.Denuncia;
import com.ifba.mariatech.model.MedidaProtetiva;
import com.ifba.mariatech.model.Ocorrencia;
import com.ifba.mariatech.model.Pessoa;
import com.ifba.mariatech.model.Relatorio;
import com.ifba.mariatech.model.Ronda;
import com.ifba.mariatech.model.Supervisor;
import com.ifba.mariatech.model.Vitima;

import jakarta.persistence.EntityNotFoundException;

/**
 * Menu de CRUD no terminal para todas as entidades do diagrama.
 * Fica em src/main/java/com/ifba/mariatech/ (mesmo pacote do MariatechApplication).
 * Não altera nenhuma entidade nem relação: só usa os repositórios.
 */
@Component
public class CrudConsoleRunner implements CommandLineRunner {

    private static final DateTimeFormatter DATA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    private final VitimaRepository vitimaRepo;
    private final AgressorRepository agressorRepo;
    private final AgenteRepository agenteRepo;
    private final SupervisorRepository supervisorRepo;
    private final AdministradorRepository adminRepo;
    private final RondaRepository rondaRepo;
    private final DenunciaRepository denunciaRepo;
    private final OcorrenciaRepository ocorrenciaRepo;
    private final MedidaProtetivaRepository medidaRepo;
    private final AlertaRepository alertaRepo;
    private final RelatorioRepository relatorioRepo;
    private final PessoaRepository pessoaRepo;

    private final Scanner in = new Scanner(System.in);

    public CrudConsoleRunner(VitimaRepository vitimaRepo, AgressorRepository agressorRepo,
                             AgenteRepository agenteRepo, SupervisorRepository supervisorRepo,
                             AdministradorRepository adminRepo, RondaRepository rondaRepo,
                             DenunciaRepository denunciaRepo, OcorrenciaRepository ocorrenciaRepo,
                             MedidaProtetivaRepository medidaRepo, AlertaRepository alertaRepo,
                             RelatorioRepository relatorioRepo, PessoaRepository pessoaRepo) {
        this.vitimaRepo = vitimaRepo;
        this.agressorRepo = agressorRepo;
        this.agenteRepo = agenteRepo;
        this.supervisorRepo = supervisorRepo;
        this.adminRepo = adminRepo;
        this.rondaRepo = rondaRepo;
        this.denunciaRepo = denunciaRepo;
        this.ocorrenciaRepo = ocorrenciaRepo;
        this.medidaRepo = medidaRepo;
        this.alertaRepo = alertaRepo;
        this.relatorioRepo = relatorioRepo;
        this.pessoaRepo = pessoaRepo;
    }

    // ======================================================================
    // MENU PRINCIPAL
    // ======================================================================
    @Override
    public void run(String... args) {
        try {
            while (true) {
                System.out.println("\n################ MARIATECH ################");
                System.out.println(" 1 - Vítimas");
                System.out.println(" 2 - Agressores");
                System.out.println(" 3 - Agentes");
                System.out.println(" 4 - Supervisores");
                System.out.println(" 5 - Administradores");
                System.out.println(" 6 - Rondas");
                System.out.println(" 7 - Denúncias");
                System.out.println(" 8 - Ocorrências");
                System.out.println(" 9 - Medidas protetivas");
                System.out.println("10 - Alertas");
                System.out.println("11 - Relatórios");
                System.out.println("12 - Pessoas (consulta geral)");
                System.out.println(" 0 - Sair do menu (a aplicação continua rodando)");
                switch (opcao()) {
                    case 1 -> menuVitima();
                    case 2 -> menuAgressor();
                    case 3 -> menuAgente();
                    case 4 -> menuSupervisor();
                    case 5 -> menuAdministrador();
                    case 6 -> menuRonda();
                    case 7 -> menuDenuncia();
                    case 8 -> menuOcorrencia();
                    case 9 -> menuMedida();
                    case 10 -> menuAlerta();
                    case 11 -> menuRelatorio();
                    case 12 -> menuPessoa();
                    case 0 -> { System.out.println("Menu encerrado."); return; }
                    default -> System.out.println("Opção inválida.");
                }
            }
        } catch (NoSuchElementException e) {
            System.out.println("\n[Entrada do terminal indisponível - menu encerrado]");
        }
    }

    private void menuCrud(String titulo, Runnable criar, Runnable listar, Runnable atualizar,
                          Runnable excluir, String[] nomesExtras, Runnable[] extras) {
        while (true) {
            System.out.println("\n===== " + titulo + " =====");
            System.out.println("1 - Cadastrar");
            System.out.println("2 - Listar");
            System.out.println("3 - Atualizar");
            System.out.println("4 - Excluir");
            for (int i = 0; i < nomesExtras.length; i++) {
                System.out.println((5 + i) + " - " + nomesExtras[i]);
            }
            System.out.println("0 - Voltar");
            int op = opcao();
            if (op == 0) return;
            switch (op) {
                case 1 -> executar(criar);
                case 2 -> executar(listar);
                case 3 -> executar(atualizar);
                case 4 -> executar(excluir);
                default -> {
                    int idx = op - 5;
                    if (idx >= 0 && idx < extras.length) executar(extras[idx]);
                    else System.out.println("Opção inválida.");
                }
            }
        }
    }

    private void executar(Runnable acao) {
        try {
            acao.run();
        } catch (NoSuchElementException e) {
            throw e;
        } catch (Exception e) {
            System.out.println("[ERRO] " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }

    // ======================================================================
    // VÍTIMA
    // ======================================================================
    private void menuVitima() {
        menuCrud("VÍTIMAS",
                () -> {
                    String cpf = texto("CPF");
                    if (vitimaRepo.existsByCpf(cpf)) { System.out.println("Já existe vítima com esse CPF."); return; }
                    Vitima v = new Vitima();
                    v.setNome(texto("Nome"));
                    v.setCpf(cpf);
                    v.setEndereco(texto("Endereço"));
                    v.setTelefone(telefone("Telefone", ""));
                    v.setHistorico(texto("Histórico"));
                    mostrar(vitimaRepo.cadastrarVitima(v), "Vítima cadastrada");
                },
                () -> {
                    var lista = vitimaRepo.findAll();
                    System.out.println("Vítimas (" + lista.size() + "):");
                    lista.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID da vítima");
                    Vitima atual = achar(vitimaRepo.findById(id), "Vítima não encontrada: " + id);
                    Vitima dados = new Vitima();
                    dados.setNome(texto("Nome", atual.getNome()));
                    dados.setCpf(texto("CPF", atual.getCpf()));
                    dados.setEndereco(texto("Endereço", atual.getEndereco()));
                    dados.setTelefone(telefone("Telefone", atual.getTelefone()));
                    dados.setHistorico(texto("Histórico", atual.getHistorico()));
                    // método do diagrama (Agente.atualizarDadosDaVitima), implementado no repositório
                    mostrar(agenteRepo.atualizarDadosDaVitima(id, dados), "Vítima atualizada");
                },
                () -> {
                    Long id = id("ID da vítima");
                    achar(vitimaRepo.findById(id), "Vítima não encontrada: " + id);
                    if (!confirmar("Isso apaga também medidas, alertas, denúncias, rondas e ocorrências dela.")) return;
                    excluirVitima(id);
                    System.out.println("Vítima excluída.");
                },
                new String[] { "Buscar por nome", "Consultar dados da vítima", "Consultar medidas da vítima",
                        "Registrar denúncia" },
                new Runnable[] {
                        () -> vitimaRepo.findByNomeContainingIgnoreCase(texto("Nome (ou parte)")).forEach(this::imprimir),
                        () -> {
                            Long id = id("ID da vítima");
                            agenteRepo.consultarDadosDaVitima(id).ifPresentOrElse(this::imprimir,
                                    () -> System.out.println("Vítima não encontrada."));
                        },
                        () -> {
                            var medidas = vitimaRepo.consultarMedidas(id("ID da vítima"));
                            System.out.println("Medidas (" + medidas.size() + "):");
                            medidas.forEach(this::imprimir);
                        },
                        () -> mostrar(vitimaRepo.registrarDenuncia(id("ID da vítima"), texto("Descrição")),
                                "Denúncia registrada")
                });
    }

    // ======================================================================
    // AGRESSOR
    // ======================================================================
    private void menuAgressor() {
        menuCrud("AGRESSORES",
                () -> {
                    String cpf = texto("CPF");
                    if (agressorRepo.existsByCpf(cpf)) { System.out.println("Já existe agressor com esse CPF."); return; }
                    Agressor a = new Agressor();
                    a.setNome(texto("Nome"));
                    a.setCpf(cpf);
                    a.setEndereco(texto("Endereço"));
                    a.setTelefone(telefone("Telefone", ""));
                    a.setHistoricoOcorrencias(texto("Histórico de ocorrências"));
                    mostrar(agressorRepo.save(a), "Agressor cadastrado");
                },
                () -> {
                    var lista = agressorRepo.findAll();
                    System.out.println("Agressores (" + lista.size() + "):");
                    lista.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID do agressor");
                    Agressor a = achar(agressorRepo.findById(id), "Agressor não encontrado: " + id);
                    a.setNome(texto("Nome", a.getNome()));
                    a.setCpf(texto("CPF", a.getCpf()));
                    a.setEndereco(texto("Endereço", a.getEndereco()));
                    a.setTelefone(telefone("Telefone", a.getTelefone()));
                    a.setHistoricoOcorrencias(texto("Histórico de ocorrências", a.getHistoricoOcorrencias()));
                    mostrar(agressorRepo.save(a), "Agressor atualizado");
                },
                () -> {
                    Long id = id("ID do agressor");
                    achar(agressorRepo.findById(id), "Agressor não encontrado: " + id);
                    if (!confirmar("Isso apaga também as medidas protetivas dele e os alertas delas.")) return;
                    excluirAgressor(id);
                    System.out.println("Agressor excluído.");
                },
                new String[] { "Buscar por nome" },
                new Runnable[] {
                        () -> agressorRepo.findByNomeContainingIgnoreCase(texto("Nome (ou parte)")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // AGENTE
    // ======================================================================
    private void menuAgente() {
        menuCrud("AGENTES",
                () -> {
                    Agente a = new Agente();
                    a.setLogin(texto("Login"));
                    a.setSenha(texto("Senha"));
                    a.setPerfil("AGENTE");
                    mostrar(agenteRepo.save(a), "Agente cadastrado");
                },
                () -> {
                    var lista = agenteRepo.findAll();
                    System.out.println("Agentes (" + lista.size() + "):");
                    lista.forEach(a -> System.out.println("  #" + a.getId() + " login=" + a.getLogin()
                            + " | perfil=" + a.getPerfil()));
                },
                () -> {
                    Long id = id("ID do agente");
                    Agente a = achar(agenteRepo.findById(id), "Agente não encontrado: " + id);
                    a.setLogin(texto("Login", a.getLogin()));
                    a.setSenha(texto("Senha", a.getSenha()));
                    mostrar(agenteRepo.save(a), "Agente atualizado");
                },
                () -> {
                    Long id = id("ID do agente");
                    achar(agenteRepo.findById(id), "Agente não encontrado: " + id);
                    if (!confirmar("Isso apaga também as rondas dele e as ocorrências delas.")) return;
                    excluirAgente(id);
                    System.out.println("Agente excluído.");
                },
                new String[] { "Realizar ronda", "Registrar ocorrência" },
                new Runnable[] {
                        () -> {
                            Long agenteId = id("ID do agente");
                            Long vitimaId = idOpcional("ID da vítima (Enter para nenhuma)");
                            mostrar(agenteRepo.realizarRonda(agenteId, vitimaId, texto("Local")), "Ronda iniciada");
                        },
                        () -> {
                            Long rondaId = id("ID da ronda");
                            Long denunciaId = idOpcional("ID da denúncia (Enter para nenhuma)");
                            mostrar(agenteRepo.registrarOcorrencia(rondaId, denunciaId, texto("Local"),
                                    texto("Observações")), "Ocorrência registrada");
                        }
                });
    }

    // ======================================================================
    // SUPERVISOR
    // ======================================================================
    private void menuSupervisor() {
        menuCrud("SUPERVISORES",
                () -> {
                    Supervisor s = new Supervisor();
                    s.setLogin(texto("Login"));
                    s.setSenha(texto("Senha"));
                    s.setPerfil("SUPERVISOR");
                    mostrar(supervisorRepo.save(s), "Supervisor cadastrado");
                },
                () -> {
                    var lista = supervisorRepo.findAll();
                    System.out.println("Supervisores (" + lista.size() + "):");
                    lista.forEach(s -> System.out.println("  #" + s.getId() + " login=" + s.getLogin()
                            + " | perfil=" + s.getPerfil()));
                },
                () -> {
                    Long id = id("ID do supervisor");
                    Supervisor s = achar(supervisorRepo.findById(id), "Supervisor não encontrado: " + id);
                    s.setLogin(texto("Login", s.getLogin()));
                    s.setSenha(texto("Senha", s.getSenha()));
                    mostrar(supervisorRepo.save(s), "Supervisor atualizado");
                },
                () -> {
                    Long id = id("ID do supervisor");
                    achar(supervisorRepo.findById(id), "Supervisor não encontrado: " + id);
                    if (!confirmar("Isso apaga também os relatórios dele.")) return;
                    relatorioRepo.deleteAll(relatorioRepo.findBySupervisorId(id));
                    supervisorRepo.deleteById(id);
                    System.out.println("Supervisor excluído.");
                },
                new String[] { "Acompanhar rondas", "Monitorar medidas", "Receber alertas" },
                new Runnable[] {
                        () -> {
                            var l = supervisorRepo.acompanharRondas();
                            System.out.println("Rondas (" + l.size() + "):");
                            l.forEach(this::imprimir);
                        },
                        () -> {
                            var l = supervisorRepo.monitorarMedidas();
                            System.out.println("Medidas ativas (" + l.size() + "):");
                            l.forEach(this::imprimir);
                        },
                        () -> {
                            var l = supervisorRepo.receberAlertas();
                            System.out.println("Alertas ativos (" + l.size() + "):");
                            l.forEach(this::imprimir);
                        }
                });
    }

    // ======================================================================
    // ADMINISTRADOR
    // ======================================================================
    private void menuAdministrador() {
        menuCrud("ADMINISTRADORES",
                () -> {
                    Administrador a = new Administrador();
                    a.setLogin(texto("Login"));
                    a.setSenha(texto("Senha"));
                    a.setPerfil("ADMIN");
                    var salvo = adminRepo.gerenciarUsuario(a);
                    System.out.println("Administrador cadastrado: #" + salvo.getId() + " login=" + salvo.getLogin());
                },
                () -> {
                    var lista = adminRepo.findAll();
                    System.out.println("Administradores (" + lista.size() + "):");
                    lista.forEach(a -> System.out.println("  #" + a.getId() + " login=" + a.getLogin()
                            + " | perfil=" + a.getPerfil()));
                },
                () -> {
                    Long id = id("ID do administrador");
                    Administrador a = achar(adminRepo.findById(id), "Administrador não encontrado: " + id);
                    a.setLogin(texto("Login", a.getLogin()));
                    a.setSenha(texto("Senha", a.getSenha()));
                    var salvo = adminRepo.gerenciarUsuario(a);
                    System.out.println("Administrador atualizado: #" + salvo.getId() + " login=" + salvo.getLogin());
                },
                () -> {
                    Long id = id("ID do administrador");
                    achar(adminRepo.findById(id), "Administrador não encontrado: " + id);
                    if (!confirmar("")) return;
                    adminRepo.removerUsuario(id);
                    System.out.println("Administrador excluído.");
                },
                new String[] { "Gerar relatório", "Acompanhar rondas" },
                new Runnable[] {
                        () -> mostrar(adminRepo.gerarRelatorio(texto("Tipo"), texto("Região")), "Relatório gerado"),
                        () -> {
                            var l = adminRepo.acompanharRondas();
                            System.out.println("Rondas (" + l.size() + "):");
                            l.forEach(this::imprimir);
                        }
                });
    }

    // ======================================================================
    // RONDA
    // ======================================================================
    private void menuRonda() {
        menuCrud("RONDAS",
                () -> {
                    Long agenteId = id("ID do agente");
                    Long vitimaId = idOpcional("ID da vítima (Enter para nenhuma)");
                    mostrar(agenteRepo.realizarRonda(agenteId, vitimaId, texto("Local")), "Ronda iniciada");
                },
                () -> {
                    var l = rondaRepo.findAll();
                    System.out.println("Rondas (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID da ronda");
                    Ronda r = achar(rondaRepo.findById(id), "Ronda não encontrada: " + id);
                    r.setLocal(texto("Local", r.getLocal()));
                    r.setStatus(texto("Status", r.getStatus()));
                    mostrar(rondaRepo.save(r), "Ronda atualizada");
                },
                () -> {
                    Long id = id("ID da ronda");
                    achar(rondaRepo.findById(id), "Ronda não encontrada: " + id);
                    if (!confirmar("Isso apaga também as ocorrências dela.")) return;
                    excluirRonda(id);
                    System.out.println("Ronda excluída.");
                },
                new String[] { "Finalizar ronda", "Buscar por agente", "Buscar por status" },
                new Runnable[] {
                        () -> mostrar(rondaRepo.finalizar(id("ID da ronda")), "Ronda finalizada"),
                        () -> rondaRepo.findByAgenteId(id("ID do agente")).forEach(this::imprimir),
                        () -> rondaRepo.findByStatus(texto("Status (Em andamento / Concluída)")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // DENÚNCIA
    // ======================================================================
    private void menuDenuncia() {
        menuCrud("DENÚNCIAS",
                () -> mostrar(vitimaRepo.registrarDenuncia(id("ID da vítima"), texto("Descrição")),
                        "Denúncia registrada"),
                () -> {
                    var l = denunciaRepo.findAll();
                    System.out.println("Denúncias (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID da denúncia");
                    Denuncia d = achar(denunciaRepo.findById(id), "Denúncia não encontrada: " + id);
                    d.setDescricao(texto("Descrição", d.getDescricao()));
                    d.setStatus(texto("Status", d.getStatus()));
                    mostrar(denunciaRepo.save(d), "Denúncia atualizada");
                },
                () -> {
                    Long id = id("ID da denúncia");
                    achar(denunciaRepo.findById(id), "Denúncia não encontrada: " + id);
                    if (!confirmar("Isso apaga também as ocorrências ligadas a ela.")) return;
                    excluirDenuncia(id);
                    System.out.println("Denúncia excluída.");
                },
                new String[] { "Atualizar só o status", "Buscar por vítima", "Buscar por status" },
                new Runnable[] {
                        () -> mostrar(denunciaRepo.atualizarStatus(id("ID da denúncia"), texto("Novo status")),
                                "Status atualizado"),
                        () -> denunciaRepo.findByVitimaId(id("ID da vítima")).forEach(this::imprimir),
                        () -> denunciaRepo.findByStatus(texto("Status")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // OCORRÊNCIA
    // ======================================================================
    private void menuOcorrencia() {
        menuCrud("OCORRÊNCIAS",
                () -> {
                    Long rondaId = id("ID da ronda");
                    Long denunciaId = idOpcional("ID da denúncia (Enter para nenhuma)");
                    mostrar(agenteRepo.registrarOcorrencia(rondaId, denunciaId, texto("Local"),
                            texto("Observações")), "Ocorrência registrada");
                },
                () -> {
                    var l = ocorrenciaRepo.findAll();
                    System.out.println("Ocorrências (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID da ocorrência");
                    Ocorrencia o = achar(ocorrenciaRepo.findById(id), "Ocorrência não encontrada: " + id);
                    o.setLocal(texto("Local", o.getLocal()));
                    o.setObservacoes(texto("Observações", o.getObservacoes()));
                    o.setSituacao(texto("Situação", o.getSituacao()));
                    mostrar(ocorrenciaRepo.save(o), "Ocorrência atualizada");
                },
                () -> {
                    Long id = id("ID da ocorrência");
                    achar(ocorrenciaRepo.findById(id), "Ocorrência não encontrada: " + id);
                    if (!confirmar("")) return;
                    ocorrenciaRepo.deleteById(id);
                    System.out.println("Ocorrência excluída.");
                },
                new String[] { "Buscar por ronda", "Buscar por denúncia", "Buscar por situação" },
                new Runnable[] {
                        () -> ocorrenciaRepo.findByRondaId(id("ID da ronda")).forEach(this::imprimir),
                        () -> ocorrenciaRepo.findByDenunciaId(id("ID da denúncia")).forEach(this::imprimir),
                        () -> ocorrenciaRepo.findBySituacao(texto("Situação")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // MEDIDA PROTETIVA
    // ======================================================================
    private void menuMedida() {
        menuCrud("MEDIDAS PROTETIVAS",
                () -> {
                    Long vitimaId = id("ID da vítima");
                    Long agressorId = id("ID do agressor");
                    MedidaProtetiva m = new MedidaProtetiva();
                    m.setVitima(achar(vitimaRepo.findById(vitimaId), "Vítima não encontrada: " + vitimaId));
                    m.setAgressor(achar(agressorRepo.findById(agressorId), "Agressor não encontrado: " + agressorId));
                    m.setDescricao(texto("Descrição"));
                    m.setDataInicio(data("Data de início (dd/MM/aaaa, Enter = hoje)", LocalDate.now()));
                    m.setDataFim(data("Data de fim (dd/MM/aaaa, Enter = sem fim)", null));
                    m.setSituacao(MedidaProtetivaRepository.ATIVA);
                    mostrar(medidaRepo.save(m), "Medida cadastrada");
                },
                () -> {
                    var l = medidaRepo.findAll();
                    System.out.println("Medidas (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID da medida");
                    MedidaProtetiva m = achar(medidaRepo.findById(id), "Medida não encontrada: " + id);
                    m.setDescricao(texto("Descrição", m.getDescricao()));
                    m.setDataFim(data("Data de fim (dd/MM/aaaa, Enter = manter)", m.getDataFim()));
                    m.setSituacao(texto("Situação", m.getSituacao()));
                    mostrar(medidaRepo.save(m), "Medida atualizada");
                },
                () -> {
                    Long id = id("ID da medida");
                    achar(medidaRepo.findById(id), "Medida não encontrada: " + id);
                    if (!confirmar("Isso apaga também os alertas dela.")) return;
                    excluirMedida(id);
                    System.out.println("Medida excluída.");
                },
                new String[] { "Verificar validade", "Buscar por vítima", "Buscar por agressor", "Buscar por situação" },
                new Runnable[] {
                        () -> {
                            boolean valida = medidaRepo.verificarValidade(id("ID da medida"));
                            System.out.println(valida ? "Medida VÁLIDA (ativa e dentro do prazo)."
                                    : "Medida NÃO está válida (expirada ou inativa).");
                        },
                        () -> medidaRepo.findByVitimaId(id("ID da vítima")).forEach(this::imprimir),
                        () -> medidaRepo.findByAgressorId(id("ID do agressor")).forEach(this::imprimir),
                        () -> medidaRepo.findBySituacao(texto("Situação (Ativa / Expirada)")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // ALERTA
    // ======================================================================
    private void menuAlerta() {
        menuCrud("ALERTAS",
                () -> {
                    Long medidaId = id("ID da medida protetiva");
                    MedidaProtetiva m = achar(medidaRepo.findById(medidaId), "Medida não encontrada: " + medidaId);
                    mostrar(alertaRepo.emitirAlerta(m, texto("Tipo do alerta")), "Alerta emitido");
                },
                () -> {
                    var l = alertaRepo.findAll();
                    System.out.println("Alertas (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID do alerta");
                    Alerta a = achar(alertaRepo.findById(id), "Alerta não encontrado: " + id);
                    a.setTipo(texto("Tipo", a.getTipo()));
                    a.setStatus(texto("Status", a.getStatus()));
                    mostrar(alertaRepo.save(a), "Alerta atualizado");
                },
                () -> {
                    Long id = id("ID do alerta");
                    achar(alertaRepo.findById(id), "Alerta não encontrado: " + id);
                    if (!confirmar("")) return;
                    alertaRepo.deleteById(id);
                    System.out.println("Alerta excluído.");
                },
                new String[] { "Buscar por status", "Buscar por medida" },
                new Runnable[] {
                        () -> alertaRepo.findByStatus(texto("Status (Ativo / ...)")).forEach(this::imprimir),
                        () -> alertaRepo.findByMedidaProtetivaId(id("ID da medida")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // RELATÓRIO
    // ======================================================================
    private void menuRelatorio() {
        menuCrud("RELATÓRIOS",
                () -> {
                    Relatorio r = new Relatorio();
                    r.setTipo(texto("Tipo"));
                    r.setRegiao(texto("Região"));
                    Long supId = idOpcional("ID do supervisor (Enter para nenhum)");
                    if (supId != null) {
                        r.setSupervisor(achar(supervisorRepo.findById(supId), "Supervisor não encontrado: " + supId));
                    }
                    mostrar(relatorioRepo.gerar(r), "Relatório gerado");
                },
                () -> {
                    var l = relatorioRepo.findAll();
                    System.out.println("Relatórios (" + l.size() + "):");
                    l.forEach(this::imprimir);
                },
                () -> {
                    Long id = id("ID do relatório");
                    Relatorio r = achar(relatorioRepo.findById(id), "Relatório não encontrado: " + id);
                    r.setTipo(texto("Tipo", r.getTipo()));
                    r.setRegiao(texto("Região", r.getRegiao()));
                    mostrar(relatorioRepo.save(r), "Relatório atualizado");
                },
                () -> {
                    Long id = id("ID do relatório");
                    achar(relatorioRepo.findById(id), "Relatório não encontrado: " + id);
                    if (!confirmar("")) return;
                    relatorioRepo.deleteById(id);
                    System.out.println("Relatório excluído.");
                },
                new String[] { "Buscar por tipo", "Buscar por região" },
                new Runnable[] {
                        () -> relatorioRepo.findByTipo(texto("Tipo")).forEach(this::imprimir),
                        () -> relatorioRepo.findByRegiao(texto("Região")).forEach(this::imprimir)
                });
    }

    // ======================================================================
    // PESSOA (consulta geral: vítimas + agressores)
    // ======================================================================
    private void menuPessoa() {
        while (true) {
            System.out.println("\n===== PESSOAS (consulta geral) =====");
            System.out.println("1 - Listar todas");
            System.out.println("2 - Buscar por nome");
            System.out.println("3 - Buscar por CPF");
            System.out.println("0 - Voltar");
            int op = opcao();
            if (op == 0) return;
            switch (op) {
                case 1 -> executar(() -> {
                    var l = pessoaRepo.findAll();
                    System.out.println("Pessoas (" + l.size() + "):");
                    l.forEach(this::imprimirPessoa);
                });
                case 2 -> executar(() -> pessoaRepo.findByNomeContainingIgnoreCase(texto("Nome (ou parte)"))
                        .forEach(this::imprimirPessoa));
                case 3 -> executar(() -> pessoaRepo.findByCpf(texto("CPF")).ifPresentOrElse(this::imprimirPessoa,
                        () -> System.out.println("Nenhuma pessoa com esse CPF.")));
                default -> System.out.println("Opção inválida.");
            }
        }
    }

    // ======================================================================
    // EXCLUSÕES EM CASCATA (apagam os dependentes pelos repositórios;
    // as relações das entidades não são alteradas)
    // ======================================================================
    private void excluirAlertasDaMedida(Long medidaId) {
        alertaRepo.deleteAll(alertaRepo.findByMedidaProtetivaId(medidaId));
    }

    private void excluirMedida(Long id) {
        excluirAlertasDaMedida(id);
        medidaRepo.deleteById(id);
    }

    private void excluirDenuncia(Long id) {
        ocorrenciaRepo.deleteAll(ocorrenciaRepo.findByDenunciaId(id));
        denunciaRepo.deleteById(id);
    }

    private void excluirRonda(Long id) {
        ocorrenciaRepo.deleteAll(ocorrenciaRepo.findByRondaId(id));
        rondaRepo.deleteById(id);
    }

    private void excluirVitima(Long id) {
        medidaRepo.findByVitimaId(id).forEach(m -> excluirMedida(m.getId()));
        denunciaRepo.findByVitimaId(id).forEach(d -> excluirDenuncia(d.getId()));
        rondaRepo.findByVitimaId(id).forEach(r -> excluirRonda(r.getId()));
        vitimaRepo.deleteById(id);
    }

    private void excluirAgressor(Long id) {
        medidaRepo.findByAgressorId(id).forEach(m -> excluirMedida(m.getId()));
        agressorRepo.deleteById(id);
    }

    private void excluirAgente(Long id) {
        rondaRepo.findByAgenteId(id).forEach(r -> excluirRonda(r.getId()));
        agenteRepo.deleteById(id);
    }

    // ======================================================================
    // IMPRESSÃO
    // ======================================================================
    private void mostrar(Object o, String titulo) {
        System.out.print(titulo + ": ");
        if (o instanceof Vitima v) imprimir(v);
        else if (o instanceof Agressor a) imprimir(a);
        else if (o instanceof Agente a) System.out.println("#" + a.getId() + " login=" + a.getLogin());
        else if (o instanceof Supervisor s) System.out.println("#" + s.getId() + " login=" + s.getLogin());
        else if (o instanceof Ronda r) imprimir(r);
        else if (o instanceof Denuncia d) imprimir(d);
        else if (o instanceof Ocorrencia oc) imprimir(oc);
        else if (o instanceof MedidaProtetiva m) imprimir(m);
        else if (o instanceof Alerta a) imprimir(a);
        else if (o instanceof Relatorio r) imprimir(r);
        else System.out.println(o);
    }

    private void imprimir(Vitima v) {
        System.out.println("  #" + v.getId() + " " + v.getNome() + " | CPF " + v.getCpf() + " | " + v.getEndereco()
                + " | tel " + v.getTelefone() + " | histórico: " + v.getHistorico());
    }

    private void imprimir(Agressor a) {
        System.out.println("  #" + a.getId() + " " + a.getNome() + " | CPF " + a.getCpf() + " | " + a.getEndereco()
                + " | tel " + a.getTelefone() + " | ocorrências: " + a.getHistoricoOcorrencias());
    }

    private void imprimirPessoa(Pessoa p) {
        System.out.println("  #" + p.getId() + " " + p.getNome() + " | CPF " + p.getCpf() + " | "
                + tipoPessoa(p));
    }

    private String tipoPessoa(Pessoa p) {
        if (p instanceof Vitima) return "Vítima";
        if (p instanceof Agressor) return "Agressor";
        return "Pessoa";
    }

    private void imprimir(Ronda r) {
        System.out.println("  #" + r.getId() + " " + r.getData() + " " + r.getHora() + " | " + r.getLocal()
                + " | " + r.getStatus()
                + " | agente " + (r.getAgente() != null ? r.getAgente().getId() : "-")
                + " | vítima " + (r.getVitima() != null ? r.getVitima().getId() : "-"));
    }

    private void imprimir(Denuncia d) {
        System.out.println("  #" + d.getId() + " " + d.getData() + " | " + d.getDescricao() + " | " + d.getStatus()
                + " | vítima " + (d.getVitima() != null ? d.getVitima().getId() : "-"));
    }

    private void imprimir(Ocorrencia o) {
        System.out.println("  #" + o.getId() + " " + o.getData() + " " + o.getHora() + " | " + o.getLocal()
                + " | " + o.getSituacao() + " | " + o.getObservacoes()
                + " | ronda " + (o.getRonda() != null ? o.getRonda().getId() : "-")
                + " | denúncia " + (o.getDenuncia() != null ? o.getDenuncia().getId() : "-"));
    }

    private void imprimir(MedidaProtetiva m) {
        System.out.println("  #" + m.getId() + " " + m.getDescricao() + " | " + m.getDataInicio() + " até "
                + m.getDataFim() + " | " + m.getSituacao()
                + " | vítima " + (m.getVitima() != null ? m.getVitima().getId() : "-")
                + " | agressor " + (m.getAgressor() != null ? m.getAgressor().getId() : "-"));
    }

    private void imprimir(Alerta a) {
        System.out.println("  #" + a.getId() + " " + a.getTipo() + " | " + a.getData() + " | " + a.getStatus()
                + " | medida " + (a.getMedidaProtetiva() != null ? a.getMedidaProtetiva().getId() : "-"));
    }

    private void imprimir(Relatorio r) {
        System.out.println("  #" + r.getId() + " " + r.getTipo() + " | região " + r.getRegiao() + " | "
                + r.getDataGeracao()
                + " | supervisor " + (r.getSupervisor() != null ? r.getSupervisor().getId() : "-"));
    }

    // ======================================================================
    // LEITURA DO TERMINAL
    // ======================================================================
    private int opcao() {
        System.out.print("Escolha: ");
        String linha = in.nextLine().trim();
        try {
            return Integer.parseInt(linha);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private String texto(String rotulo) {
        System.out.print(rotulo + ": ");
        return in.nextLine().trim();
    }

    /** Em atualizações: Enter mantém o valor atual. */
    private String texto(String rotulo, String atual) {
        System.out.print(rotulo + " [" + atual + "]: ");
        String linha = in.nextLine().trim();
        return linha.isEmpty() ? atual : linha;
    }

    private Long id(String rotulo) {
        System.out.print(rotulo + ": ");
        String linha = in.nextLine().trim();
        try {
            return Long.parseLong(linha);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Número inválido: '" + linha + "'");
        }
    }

    private Long idOpcional(String rotulo) {
        System.out.print(rotulo + ": ");
        String linha = in.nextLine().trim();
        if (linha.isEmpty()) return null;
        try {
            return Long.parseLong(linha);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Número inválido: '" + linha + "'");
        }
    }

    /** Telefone como String. Em atualizações: Enter mantém o valor atual. */
    private String telefone(String rotulo, String atual) {
        String valor = atual == null ? "" : atual;
        System.out.print(rotulo + (valor.isEmpty() ? "" : " [" + valor + "]") + ": ");
        String linha = in.nextLine().trim();
        return linha.isEmpty() ? valor : linha;
    }

    private LocalDate data(String rotulo, LocalDate padrao) {
        System.out.print(rotulo + ": ");
        String linha = in.nextLine().trim();
        if (linha.isEmpty()) return padrao;
        try {
            return LocalDate.parse(linha, DATA);
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida (use dd/MM/aaaa): " + linha);
        }
    }

    private boolean confirmar(String aviso) {
        if (!aviso.isEmpty()) System.out.println("ATENÇÃO: " + aviso);
        System.out.print("Confirmar exclusão? (s/n): ");
        return in.nextLine().trim().equalsIgnoreCase("s");
    }

    private <T> T achar(Optional<T> opt, String mensagem) {
        return opt.orElseThrow(() -> new EntityNotFoundException(mensagem));
    }
}