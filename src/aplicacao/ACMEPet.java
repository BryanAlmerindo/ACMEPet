package aplicacao;

import dados.*;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;

public class ACMEPet {

    private HashSet<Integer> hashDeCodigosUnicos;
    private Bicharada bicharada;

    public ACMEPet() {
        Locale.setDefault(Locale.US);
        bicharada = new Bicharada();
     }

    public void executar() {
        Path dadosCodigos = Paths.get("dados.txt");
        Path relatorioGerado = Paths.get("relatorio.txt");
        try (PrintWriter pw = new PrintWriter(Files.newBufferedWriter(relatorioGerado, Charset.defaultCharset()))) {

            cadastrarAves(pw);
            cadastrarMamiferos(pw);
            mostrarValoresDeTodosOsPets(pw);
            mostrarPetComMaiorValorBases(pw);
            mostrarOsDadosDeUmDeterminadoPet(pw, dadosCodigos);
            removerUmDeterminadoPet(pw, dadosCodigos);
            mostrarQuantidadeDeAvesQueVoam(pw);
            mostrarMamiferoComPeloMaisCurtoMaisPesado(pw);
            quantidadeDePeloPossuiMaisMamiferosCadastrados(pw);

        } catch (IOException e) {
            System.out.println("Erro gerar relatorio " + e.getMessage());
        }
    }

    private void cadastrarAves(PrintWriter pw) {
        Path avesCsv = Paths.get("aves.csv");


        try (BufferedReader leitorArquivo = Files.newBufferedReader(avesCsv, Charset.defaultCharset())) {

            String linha = null;

            while ((linha = leitorArquivo.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                String[] divisaoDosDados = linha.split(",");

                if (divisaoDosDados.length < 4) {
                    continue;
                }

                int codigoAve = Integer.parseInt(divisaoDosDados[0].trim());
                String nomeAve = divisaoDosDados[1].trim();
                double valorAve = Double.parseDouble(divisaoDosDados[2].trim());
                boolean aveVoa = Boolean.parseBoolean(divisaoDosDados[3].trim());

                if (hashDeCodigosUnicos.contains(codigoAve) == false) {

                    Ave aveCriada = new Ave(codigoAve, nomeAve, valorAve, aveVoa);
                    bicharada.create(aveCriada);
                    hashDeCodigosUnicos.add(codigoAve);
                    pw.println("1: " + codigoAve + " - " + nomeAve + " - " + valorAve + " - " + aveVoa);
                } else {
                    pw.println("1: Erro: codigo repetido: " + codigoAve);
                }
            }


        } catch (IOException exception) {
            pw.println("Erro: " + exception.getMessage());
        }

    }

    private void cadastrarMamiferos(PrintWriter pw) {
        Path mamiferosCsv = Paths.get("mamiferos.csv");

        try (BufferedReader leitorArquivo = Files.newBufferedReader(mamiferosCsv, Charset.defaultCharset())) {
            String linha = null;

            while ((linha = leitorArquivo.readLine()) != null) {
                if (linha.trim().isEmpty()) continue;

                String[] divisaoDosDados = linha.split(",");

                if (divisaoDosDados.length < 5) {
                    continue;
                }

                int codigoMamifero = Integer.parseInt(divisaoDosDados[0].trim());
                String nomeMamifero = divisaoDosDados[1].trim();
                double valorMamifero = Double.parseDouble(divisaoDosDados[2].trim());
                double pesoMamifero = Double.parseDouble(divisaoDosDados[3].trim());
                Pelo peloMamifero = Pelo.valueOf(divisaoDosDados[4].trim());

                if (hashDeCodigosUnicos.contains(codigoMamifero) == false) {

                    Mamifero mamiferoCriado = new Mamifero(codigoMamifero, nomeMamifero, valorMamifero, pesoMamifero, peloMamifero);
                    bicharada.create(mamiferoCriado);
                    hashDeCodigosUnicos.add(codigoMamifero);
                    pw.println("2: " + codigoMamifero + " - " + nomeMamifero + " - " + valorMamifero + " - " + pesoMamifero + " - " + peloMamifero);

                } else {
                    pw.println("2: Erro: codigo repetido: " + codigoMamifero);
                }
            }

        } catch (IOException exception) {
            pw.println("Erro: " + exception.getMessage());
        }
    }

    private void mostrarValoresDeTodosOsPets(PrintWriter pw) {
        ArrayList<Pet> listaPets = bicharada.consultarTodosOsPets();
        if (listaPets.isEmpty()) {
            pw.println("3: Nenhum pet cadastrado.");
        }
        for (Pet petAuxiliar : listaPets) {
            pw.println(String.format("3: %.2f", petAuxiliar.calculaValor()));
        }
    }

    private void mostrarPetComMaiorValorBases(PrintWriter pw) {
        Pet petComMaiorValor = bicharada.petMaiorValor();
        if (petComMaiorValor == null) {
            pw.println("4: Nenhum pet cadastrado.");
        }
        pw.println("4: " + petComMaiorValor.toString());
    }

    private void mostrarOsDadosDeUmDeterminadoPet(PrintWriter pw, Path dadosCodigos) {
        Pet auxiliar = null;

        try (BufferedReader leitorArquivo = Files.newBufferedReader(dadosCodigos, Charset.defaultCharset())) {
            String linha = null;
            int codigo;

            linha = leitorArquivo.readLine();
            codigo = Integer.parseInt(linha);

            auxiliar = bicharada.petPorCodigo(codigo);

            if (auxiliar != null) {
                pw.println("5: " + auxiliar.toString());
            } else {
                pw.println("5: Pet nao encontrado.");
            }

        } catch (IOException e) {
            pw.println("Erro: " + e.getMessage());
        }
    }

    private void removerUmDeterminadoPet(PrintWriter pw, Path dadosCodigos) {

        try (BufferedReader leitorArquivo = Files.newBufferedReader(dadosCodigos, Charset.defaultCharset())) {
            String linha = null;
            int codigo;

            linha = leitorArquivo.readLine();
            linha = leitorArquivo.readLine();
            codigo = Integer.parseInt(linha);

            if (bicharada.delete(codigo)) {
                pw.println("6: Pet removido, codigo: " + codigo);
            } else {
                pw.println("6: Pet nao encontrado.");
            }

        } catch (IOException e) {
            pw.println("Erro: " + e.getMessage());
        }
    }

    private void mostrarQuantidadeDeAvesQueVoam(PrintWriter pw) {
        int quantidadeAvesQueVoam = bicharada.consultarAvesVoadoras();
        pw.println("7: Quantidade de aves que voam: " + quantidadeAvesQueVoam);
    }

    private void mostrarMamiferoComPeloMaisCurtoMaisPesado(PrintWriter pw) {
        Pet mamiferoPeloCurtoPesado = bicharada.mamiferoPeloCurtoMaisPesado();
        if (mamiferoPeloCurtoPesado != null) {
            pw.println("8: " + mamiferoPeloCurtoPesado.toString());
        } else {
            pw.println("8: Nenhum mamifero de pelo curto encontrado.");
        }
    }

    private void quantidadeDePeloPossuiMaisMamiferosCadastrados(PrintWriter pw) {
        Pelo peloMaisComum = bicharada.tipoDePeloComMaisMamiferos();

        if (peloMaisComum != null) {
            int qtdPeloMaisComum = bicharada.quantidadeTipoDePeloComMaisMamiferos();
            pw.println("9: " + peloMaisComum + " - " + qtdPeloMaisComum);
        } else {
            pw.println("9: Nenhum mamifero cadastrado.");
        }
    }
}