package dados;

import java.util.*;

public class Bicharada implements Crud {
    private ArrayList<Pet> pets;

    public Bicharada() {
        pets = new ArrayList<>();
    }

    @Override
    public boolean create(Object o) {
        if (o instanceof Pet) {
            pets.add((Pet) o);
            return true;
        }
        return false;
    }

    @Override
    public Object retrieve(int codigo) {
        if (pets.isEmpty()) {
            return null;
        }
        for (Pet pet : pets) {
            if (pet.getCodigo() == codigo) {
                return pet;
            }
        }
        return null;
    }

    @Override
    public boolean update(int codigo, Object o) {
        if (pets.isEmpty()) {
            return false;
        }
        for (int i = 0; i < pets.size(); i++) {
            Pet petAuxiliar = pets.get(i);
            if (petAuxiliar.getCodigo() == codigo) {
                pets.set(i, (Pet) o);
                return true;
            }
        }
        return false;
    }

    public boolean delete(int codigo) {
        if (pets.isEmpty()) {
            return false;
        }

        for (Object auxiliar : pets) {
            if (auxiliar instanceof Pet) {
                Pet petAuxiliar = (Pet) auxiliar;
                if (petAuxiliar.getCodigo() == codigo) {
                    pets.remove(petAuxiliar);
                    return true;
                }
            }
        }
        return false;
    }

    public ArrayList<Pet> consultarTodosOsPets() {
        ArrayList<Pet> copiaLista = (ArrayList<Pet>) pets.clone();
        return copiaLista;
    }

    public int consultarAvesVoadoras() {
        int qtdAvesQueVoam = 0;

        for (Object auxiliar : pets) {
            if (auxiliar instanceof Ave) {
                Ave aveEncontrada = (Ave) auxiliar;
                if (aveEncontrada.getVoa() == true) {
                    qtdAvesQueVoam++;
                }
            }
        }
        return qtdAvesQueVoam;
    }

    public Pet petMaiorValor() {
        if (pets.isEmpty()) {
            return null;
        }

        double maiorValorBase = 0;
        Pet petMaiorValor = null;

        for (Pet auxiliar : pets) {
            if (auxiliar.getValorBase() > maiorValorBase) {
                maiorValorBase = auxiliar.getValorBase();
                petMaiorValor = auxiliar;
            }
        }
        return petMaiorValor;
    }

    public Pet mamiferoPeloCurtoMaisPesado() {
        if (pets.isEmpty()) {
            return null;
        }

        double peso = 0;
        Pet mamiferoPeloCurtoMaisPesado = null;

        for (Pet auxiliar : pets) {

            if (auxiliar instanceof Mamifero) {
                Mamifero mamiferoAux = (Mamifero) auxiliar;
                if (mamiferoAux.getPelo() == Pelo.CURTO) {
                    if (mamiferoAux.getPeso() > peso) {
                        peso = mamiferoAux.getPeso();
                        mamiferoPeloCurtoMaisPesado = mamiferoAux;
                    }
                }
            }
        }
        return mamiferoPeloCurtoMaisPesado;
    }


    public Pet petPorCodigo(int codigo) {
        if (pets.isEmpty()) {
            return null;
        }
        for (Pet auxiliar : pets) {
            if (auxiliar instanceof Pet) {
                Pet petAuxiliar = (Pet) auxiliar;
                if (petAuxiliar.getCodigo() == codigo) {
                    return petAuxiliar;
                }
            }
        }
        return null;
    }

    public Pelo tipoDePeloComMaisMamiferos() {
        if (pets.isEmpty()) {
            return null;
        }
        int qtdPeloCurto = 0;
        int qtdPeloMedio = 0;
        int qtdPeloLongo = 0;
        int qtdMamiferos = 0;

        for (Pet aux : pets) {
            if (aux instanceof Mamifero) {
                Mamifero m = (Mamifero) aux;
                qtdMamiferos++;
                if (m.getPelo() == Pelo.CURTO) {
                    qtdPeloCurto++;
                } else if (m.getPelo() == Pelo.MEDIO) {
                    qtdPeloMedio++;
                } else if (m.getPelo() == Pelo.LONGO) {
                    qtdPeloLongo++;
                }
            }
        }

        if (qtdMamiferos == 0) {
            return null;
        }

        Pelo peloMaisComum = Pelo.CURTO;
        int maiorQtd = qtdPeloCurto;

        if (qtdPeloMedio > maiorQtd) {
            peloMaisComum = Pelo.MEDIO;
        }

        if (qtdPeloLongo > maiorQtd) {
            peloMaisComum = Pelo.LONGO;
        }

        if (peloMaisComum == null) {
            return null;
        }

        return peloMaisComum;
    }

    public int quantidadeTipoDePeloComMaisMamiferos() {
        if (pets.isEmpty()) {
            return 0;
        }
        int qtdPeloCurto = 0;
        int qtdPeloMedio = 0;
        int qtdPeloLongo = 0;

        for (Pet aux : pets) {
            if (aux instanceof Mamifero) {
                Mamifero m = (Mamifero) aux;
                if (m.getPelo() == Pelo.CURTO) {
                    qtdPeloCurto++;
                } else if (m.getPelo() == Pelo.MEDIO) {
                    qtdPeloMedio++;
                } else if (m.getPelo() == Pelo.LONGO) {
                    qtdPeloLongo++;
                }
            }
        }

        int maiorQtd = qtdPeloCurto;

        if (qtdPeloMedio > maiorQtd) {
            maiorQtd = qtdPeloMedio;
        }

        if (qtdPeloLongo > maiorQtd) {
            maiorQtd = qtdPeloLongo;
        }

        return maiorQtd;
    }
}
