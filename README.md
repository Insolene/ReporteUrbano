<p align="center">
  <img src="C:/Users/gabri/AndroidStudioProjects/ReporteUrbano/docs/icone.png" alt="Ícone do Reporte Urbano" width="120">
</p>

<h1 align="center">Reporte Urbano</h1>

<p align="center">
  Aplicativo Android para o registro colaborativo de problemas de infraestrutura urbana,
  como buracos, falhas de iluminação, calçadas danificadas e alagamentos.
</p>

<p align="center">
  <img alt="Kotlin" src="https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white">
  <img alt="Plataforma" src="https://img.shields.io/badge/plataforma-Android-3DDC84?logo=android&logoColor=white">
  <img alt="Arquitetura" src="https://img.shields.io/badge/arquitetura-MVVM-1F4E79">
  <img alt="Desenvolvimento" src="https://img.shields.io/badge/desenvolvimento-orientado%20a%20testes-2E7D32">
</p>

---

## Sobre o projeto

Problemas como buracos nas vias e postes apagados afetam a segurança e a qualidade de vida nos bairros,
mas os moradores nem sempre têm um canal simples para comunicá-los. O **Reporte Urbano** permite que o
morador registre uma ocorrência em poucos toques, acompanhe a situação dela e compartilhe um texto pronto
com o órgão responsável.

O projeto nasceu de um questionário com moradores dos bairros Volta Grande e São Luiz, em Brusque (SC), e
foi desenvolvido com **desenvolvimento orientado a testes (TDD)** e **Scrum**, como trabalho de
curricularização da extensão do curso de Análise e Desenvolvimento de Sistemas da UNIVALI.

## Funcionalidades

- **Registrar ocorrência:** categoria (buraco, iluminação, calçada, alagamento ou outro), descrição,
  endereço ou ponto de referência, foto opcional escolhida da galeria e data automática.
- **Lista de ocorrências:** cards com miniatura da foto, categoria, situação e contador de apoios, com
  filtros por categoria e por situação em um painel acessado pelo ícone de filtro.
- **Detalhes:** foto em destaque e situação alterada com um toque (registrada, encaminhada ou resolvida).
- **"Eu também vi":** cada pessoa pode apoiar uma ocorrência uma única vez (por aparelho), o que mostra
  quantos moradores enfrentam o mesmo problema.
- **Compartilhar:** gera um texto pronto com os dados da ocorrência, para enviar ao canal oficial por
  e-mail ou aplicativo de mensagens.
- **Funciona sem internet e sem cadastro:** os dados ficam apenas no aparelho.

## Telas

<p align="center">
  <img src="C:\Users\gabri\AndroidStudioProjects\ReporteUrbano\docs\telas.png" alt="Telas do aplicativo: lista, nova ocorrência e detalhes" width="800">
</p>

## Tecnologias

| Área | Tecnologia |
|---|---|
| Linguagem | Kotlin |
| Interface | Jetpack Compose com Material 3 |
| Navegação | Navigation Compose |
| Arquitetura | MVVM (View, ViewModel, domínio e dados) |
| Banco de dados | Room (SQLite) com KSP |
| Imagens | Coil e Photo Picker do Android |
| Testes | JUnit 4, kotlinx-coroutines-test e Compose UI Test |
| Gestão | Scrum, com quadro Kanban no Trello |

## Arquitetura

```
Interface (Compose)   ListaScreen · NovaOcorrenciaScreen · DetalheScreen
        │
ViewModel             OcorrenciaViewModel (estado e filtros)
        │                       └── Domínio: ValidadorOcorrencia · TextoCompartilhamento
Repositório           OcorrenciaRepository (interface)
        │
Dados                 Room (OcorrenciaDao · AppDatabase) · ArmazenamentoFotos
```

A interface `OcorrenciaRepository` permite trocar o banco Room por uma versão em memória nos testes do
ViewModel.

### Estrutura de pastas

```
app/src/
├── main/java/com/example/reporteurbano/
│   ├── data/        Ocorrencia, OcorrenciaDao, AppDatabase, OcorrenciaRepository, ArmazenamentoFotos
│   ├── domain/      ValidadorOcorrencia, TextoCompartilhamento
│   ├── ui/          telas, componentes, OcorrenciaViewModel e tema
│   └── MainActivity.kt
├── test/            testes unitários e de ViewModel
└── androidTest/     teste de interface (Compose UI Test)
```

## Como executar

**Pré-requisitos:** Android Studio atualizado, com o Android SDK exigido pelas dependências do Compose
(veja `compileSdk` no `app/build.gradle.kts`), e um celular Android ou um emulador.

1. Clone o repositório:
   ```bash
   git clone https://github.com/SEU-USUARIO/reporte-urbano.git
   ```
2. Abra a pasta no **Android Studio** e aguarde o **Sync** do Gradle.
3. Conecte o celular (com a depuração USB ligada) ou abra um emulador.
4. Clique em **Run** (▶).

> O aplicativo não está publicado na Play Store. Desde 30/09/2026, no Brasil, a instalação de apps não
> registrados fora da loja exige um fluxo avançado do Android, por isso a forma recomendada de testar é
> executar o projeto pelo Android Studio.

## Testes

O projeto segue o ciclo do TDD: escrever o teste e vê-lo falhar, escrever o código mínimo para que passe,
refatorar e rodar toda a suíte (regressão).

| Classe de teste | Tipo | Testes |
|---|---|---|
| `ValidadorOcorrenciaTest` | Unitário | 6 |
| `TextoCompartilhamentoTest` | Unitário | 2 |
| `OcorrenciaViewModelTest` | Unitário e de integração (repositório em memória) | 7 |
| `NovaOcorrenciaScreenTest` | Interface (instrumentado) | 2 |

**Testes unitários** (não precisam de celular):

```bash
./gradlew test
```

**Teste de interface** (precisa de celular ou emulador conectado):

```bash
./gradlew connectedAndroidTest
```

No Android Studio, também é possível clicar com o botão direito em `app/src/test` ou
`app/src/androidTest` e escolher **Run Tests**. Para ver a cobertura, use **Run with Coverage**.

## Decisões e limitações

- **Somente Android:** o app é nativo, em Kotlin e Compose.
- **Sem servidor nem contas de usuário:** o "Eu também vi" vale por aparelho, e as ocorrências não são
  compartilhadas entre aparelhos.
- **Foto pela galeria:** a captura direta pela câmera ficou para uma versão futura.
- **Localização por texto:** não há mapa nem GPS.
- **Repositório falso nos testes:** no lugar do Mockito, usa-se uma implementação em memória, mais simples de
  ler e suficiente para o escopo.

## Próximos passos

- Servidor, contas de usuário e sincronização entre aparelhos.
- Mapa, GPS e captura de foto pela câmera.
- Integração com os sistemas de ouvidoria dos órgãos públicos.
- Testes instrumentados com o Room e medições de desempenho.
- Publicação na Play Store e validação ampliada com moradores, usando a escala SUS.

## Contexto acadêmico

Trabalho da curricularização da extensão, com o tema **"Resolvendo problemas na comunidade em que estamos
inseridos"**, do curso de Análise e Desenvolvimento de Sistemas da Universidade do Vale do Itajaí (UNIVALI).
O relatório completo, com o planejamento (Etapa 1) e a aplicação, os testes e a validação (Etapa 2), é
parte da entrega da disciplina.

## Autor

**Gabriel De Souza e Silva**
Análise e Desenvolvimento de Sistemas – UNIVALI

## Licença

Projeto acadêmico, desenvolvido para fins educacionais.
