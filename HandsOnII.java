package com.mycompany.handsonii;
import java.util.Scanner;
import java.lang.Math;

public class HandsOnII {
    
    //1. exibir a carinha
    public static void questao1 (){
        System.out.println(" +\"\"\"\"\"+");
        System.out.println("[| o o |]");
        System.out.println(" |  ^  |");
        System.out.println(" | '-' |");
        System.out.println(" +-----+");
    }
    
    //2. distância entre dois pontos
    public static void questao2(){
        /*double lon1, lat1, lon2, lat2;
        double x1, y1, x2, y2;
        double distancia;
        double raio = 6371.01;*/
        //x = longitude
        //y = latitude
        //fórmula: d = raio * arccos(sin(x1) * sin(x2) + cos(x1) * cos(x2) * cos(y1 - y2))
        //Raio da Terra r = 6371,01 quilômetros 
        
        /*
        System.out.println("Insira as coordenadas do primeiro ponto: ");
        System.out.print("Latitude: ");
        lon1 = sc.nextDouble();
        System.out.print("Latitude: ");
        lat1 = sc.nextDouble();
        
        System.out.println("Insira as coordenadas do segundo ponto: ");
        System.out.print("Longitude: ");
        lon2 = sc.nextDouble();
        System.out.print("Latitude: ");
        lat2 = sc.nextDouble();
        
        x1 = Math.toRadians(lon1);
        y1 = Math.toRadians(lat1);
        x2 = Math.toRadians(lon2);
        y2 = Math.toRadians(lat2);
        
        double sinX1, sinX2;
        sinX1 = Math.sin(x1);
        sinX2 = Math.sin(x2);
        
        double cosX1, cosX2;
        cosX1 = Math.cos(x1);
        cosX2 = Math.cos(x2);
        
        double cosY1Y2;
        cosY1Y2 = Math.cos(y1 - y2);
        
        distancia = raio * Math.acos(sinX1 * sinX2 + cosX1 * cosX2 * cosY1Y2);
        
        System.out.println("A distância de [" + lon1 + ", " + lat1 + "] e [" + lon2 + ", " + lat2 + "] é igual a: " + distancia + " km.");
        */
        
        System.out.println("Distância entre dois pontos. [x1, y1] e [x2, y2]");
        Scanner sc = new Scanner(System.in);
        //x costuma ser longitude e y latitude, mas convencionalmente se adota lat, long
        double distancia;
        double raio = 6371.01;
        double latA, lonA, latB, lonB;
        
        //latitude e longitude ponto 1
        System.out.println(" == Insira as coordenadas do ponto A ==");
        System.out.println("Latitude: ");
        latA = sc.nextDouble();
        System.out.println("Longitude: ");
        lonA = sc.nextDouble();
        
        //latitude e longitude ponto B
        System.out.println(" == Insira as coordenadas do ponto B ==");
        System.out.println("Latitude: ");
        latB = sc.nextDouble();
        System.out.println("Longitude: ");
        lonB = sc.nextDouble();
        
        //converter para radianos
        
        double radLatA, radLonA, radLatB, radLonB;
        radLatA = Math.toRadians(latA);
        radLonA = Math.toRadians(lonA);
        radLatB = Math.toRadians(latB);
        radLonB = Math.toRadians(lonB);
        
        //cálculo da distancia
        //d = raio * arccos(sin(x1) * sin(x2) + cos(x1) * cos(x2) * cos(y1 - y2)) 
        
        distancia = raio * Math.acos(Math.sin(radLatA) * Math.sin(radLatB) + Math.cos(radLatA) * Math.cos(radLatB) * Math.cos(radLonA - radLonB));
        System.out.print("A distância entre os pontos [" + latA + ", " +  lonA + "] e [" + latB + ", " + lonB + "] é de ");
        System.out.printf("%.2f", distancia);
        System.out.println(" km");
    }
    
    //3. contar caracteres
    
    public static void questao3(){
        Scanner sc = new Scanner(System.in);
        int contarLetras = 0, contarNumeros = 0, contarEspacos = 0, contarCarEsp = 0;
        System.out.println("Digite uma palavra ou frase: ");
        String texto = sc.nextLine();
        for(int i = 0; i < texto.length(); i++){
            char c = Character.toLowerCase(texto.charAt(i));
            if(c == 'a' || c == 'b' || c == 'd' || c == 'e' || c == 'f' || c == 'g' || c == 'h' || c == 'i' || c == 'j' || c == 'k' || c == 'l' || c == 'm' || c == 'n' || c == 'o' || c == 'p' || c == 'q' || c == 'r' || c == 's' || c == 't' || c == 'u' || c == 'v' || c == 'w' || c == 'x' || c == 'y' || c == 'z'){
                contarLetras++;
            } else if (c == '1' || c == '2' || c == '3' || c == '4' || c == '5' || c == '6' || c == '7' || c == '8' || c == '9' || c == '0'){
                contarNumeros++;
            } else if (c == ' '){
                contarEspacos++;
            } else {
                contarCarEsp++;
            }
        }
        System.out.println("Letras: " + contarLetras);
        System.out.println("Números: " + contarNumeros);
        System.out.println("Espaços: " + contarEspacos);
        System.out.println("Caracteres especiais: " + contarCarEsp);
    }
    
    //4. questão de múltipla escolha
    
    public static void questao4(){
        Scanner sc = new Scanner(System.in);
        int escolhaDisciplina = 0;
        System.out.println("1. Algoritmos e Programação | Severino");
        System.out.println("2. Algoritmos e Programação | Rafaela");
        System.out.println("3. Interação e UX | Daniel");
        System.out.println("4. Interação e UX | Leonardo");
        System.out.println("5. Bônus...");
        System.out.println("Escolha uma disciplina e eu te darei uma questão. . . 🔮");
        escolhaDisciplina = sc.nextInt();
        switch(escolhaDisciplina){
            case 1:
                //to fazendo algo de errado mas é sobre
                String respostaUm;
                int i = 0, erro1 = 0;
                do {
                    System.out.println("Questão. Qual desses se refere à adição de texto com quebra de linha em Java?");
                    System.out.println("A. System.out.printf");
                    System.out.println("B. System.out.println");
                    System.out.println("C. System.out.print");
                    System.out.println("D. System.out.print.Line");
                    System.out.println("E. System.out.print.Char");
                    System.out.println("DIGITE SUA RESPOSTA");
                    respostaUm = sc.next();
                    char ch = Character.toLowerCase(respostaUm.charAt(0));
                    if(ch == 'b'){
                        System.out.println("Resposta correta!");
                        break;
                    }else{
                        System.out.println("Resposta incorreta!");
                        erro1 = erro1 + 1;
                    }
                    i++;
                }while(erro1 < 3);
                if (erro1 >= 3){
                    System.out.println("Número de tentativas esgotado!");
                }
            break;
                
            case 2:
                String respostaDois;
                int j = 0, erro2 = 0;
                do {
                    System.out.println("Questão. Qual desses se refere ao 'switch' em Portugol");
                    System.out.println("A. Troca");
                    System.out.println("B. Opção/opcao");
                    System.out.println("C. Escolha");
                    System.out.println("D. Mudar");
                    System.out.println("E. Caso");
                    System.out.println("DIGITE SUA RESPOSTA");
                    respostaDois = sc.next();
                    char c = Character.toLowerCase(respostaDois.charAt(0));
                    if(c == 'c'){
                        System.out.println("Resposta correta!");
                    }else{
                        System.out.println("Resposta incorreta!");
                        erro2 = erro2 + 1;
                    }
                    j++;
                }while(j < 1 && erro2 < 3);
                if (erro2 >= 3){
                    System.out.println("Número de tentativas esgotado!");
                }
            break;
            
            case 3:
                String respostaTres;
                int k = 0, erro3 = 0;
                do {
                    System.out.println("Questão. Qual desses comandos é usado no Prompt de Comando para verificar a versão do Java instalada na máquina?");
                    System.out.println("A. jdk ver");
                    System.out.println("B. jdk version");
                    System.out.println("C. java -ver");
                    System.out.println("D. java version");
                    System.out.println("E. java -version");
                    System.out.println("DIGITE SUA RESPOSTA");
                    respostaTres = sc.next();
                    char car = Character.toLowerCase(respostaTres.charAt(0));
                    if(car == 'e'){
                        System.out.println("Resposta correta!");
                    }else{
                        System.out.println("Resposta incorreta!");
                        erro3 = erro3 + 1;
                    }
                    k++;
                }while(k < 1 && erro3 < 3);
                if (erro3 >= 3){
                    System.out.println("Número de tentativas esgotado!");
                }
            break;
            
            case 4:
                String respostaQuatro;
                int l = 0, erro4 = 0;
                do {
                    System.out.println("Questão. Qual dessas palavras se refere, na UX, à capacidade de um usuário de aprender a utilizar o sistema em tempo hábil?");
                    System.out.println("A. Aprendibilidade");
                    System.out.println("B. Usabilidade");
                    System.out.println("C. Memorabilidade");
                    System.out.println("D. Criatividade");
                    System.out.println("E. Ensinabilidade");
                    System.out.println("DIGITE SUA RESPOSTA");
                    respostaQuatro = sc.next();
                    char cara = Character.toLowerCase(respostaQuatro.charAt(0));
                    if(cara == 'a'){
                        System.out.println("Resposta correta!");
                    }else{
                        System.out.println("Resposta incorreta!");
                        erro4 = erro4 + 1;
                    }
                    l++;
                }while(l < 1 && erro4 < 3);
                if (erro4 >= 3){
                    System.out.println("Número de tentativas esgotado!");
                }
            break;
              
            case 5:
                String respostaCinco;
                int m = 0, erro5 = 0;
                do {
                    System.out.println("Questão. Qual dessas universidades não faz parte do Ecossistema Ânima?");
                    System.out.println("A. Una");
                    System.out.println("B. UniBH");
                    System.out.println("C. UniRitter");
                    System.out.println("D. Uniube");
                    System.out.println("E. USJT");
                    System.out.println("DIGITE SUA RESPOSTA");
                    respostaCinco = sc.next();
                    char carac = Character.toLowerCase(respostaCinco.charAt(0));
                    if(carac == 'd'){
                        System.out.println("Resposta correta!");
                    }else{
                        System.out.println("Resposta incorreta!");
                        erro5 = erro5 + 1;
                    }
                    m++;
                }while(m < 1 && erro5 < 3);
                if (erro5 >= 3){
                    System.out.println("Número de tentativas esgotado!");
                }
            break;
            
            default:
                System.out.println("Opção inválida!");
            break;
        }
    }
    
    //5 | EXTRA. inverter a palavra
    
    public static void palavraInvertida(){
        Scanner sc = new Scanner(System.in);
        String texto;
        System.out.println("Digite uma palavra: ");
        texto = sc.next();
        for(int i = texto.length()-1; i >= 0; i--){
            char c = texto.charAt(i);
            System.out.print(c);
        }
        System.out.println("\n");
    }
    
    //6 | EXTRA. cinco patinhos
    
    public static void cincoPatinhos(){
        int opcao = 0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Vamos cantar a música dos cinco patinhos?");
        System.out.println("1: Sim");
        System.out.println("2: Não");
        opcao = sc.nextInt();
        switch(opcao){
            case 1:
                for(int i = 5; i >=1; i--){
                    if(i > 2){
                        System.out.println(i + " patinhos foram passear");
                        System.out.println("Além das montanhas para brincar");
                        System.out.println("A mamãe gritou \"quá quá quá quá\"");
                        System.out.println("Mas só " + (i - 1) + " patinhos voltaram de lá");
                        System.out.println("\n");
                    }else if(i == 2){
                        System.out.println(i + " patinhos foram passear");
                        System.out.println("Além das montanhas para brincar");
                        System.out.println("A mamãe gritou \"quá quá quá quá\"");
                        System.out.println("Mas só " + (i - 1) + " patinho voltou de lá");
                        System.out.println("\n");
                    }else if(i == 1){
                        System.out.println(i + " patinho foi passear");
                        System.out.println("Além das montanhas para brincar");
                        System.out.println("A mamãe gritou \"quá quá quá quá\"");
                        System.out.println("Mas nenhum patinho voltou de lá");
                        System.out.println("\n");
                    }
                }
                System.out.println("A mãe patinha ficou tão triste naquele dia");
                System.out.println("Onde será que estavam os seus patinhos?");
                System.out.println("Mas essa história vai ter um final feliz");
                System.out.println("Sabem por quê?");
                
                System.out.println("\n");
                
                System.out.println("A mamãe patinha foi procurar");
                System.out.println("Além das montanhas, na beira do mar");
                System.out.println("A mamãe gritou \"quá quá quá quá\"");
                System.out.println("E os cinco patinhos voltaram de lá");
                break;
                
            case 2:
                System.out.println("Ok então. Programa finalizado.");
                break;
        }
    }
    
      
    //método principal
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcao = 0;
        System.out.println("==== MENU ====");
        System.out.println("Escolha uma opção: ");
        System.out.println("1. Carinha");
        System.out.println("2. Distância entre dois pontos");
        System.out.println("3. Contagem de caracteres");
        System.out.println("4. Questões das disciplinas");
        System.out.println("EXTRA. Palavra Invertida");
        System.out.println("EXTRA. Cinco patinhos");
        opcao = sc.nextInt();
        switch(opcao){
            case 1:
                questao1();
                break;
            case 2:
                questao2();
                break;
            case 3:
                questao3();
                break;
            case 4:
                questao4();
                break;
            case 5:
                palavraInvertida();
                break;
            case 6:
                cincoPatinhos();
                break;
            default:
                System.out.println("Opção inválida!");
                break;
                
        }
    }
    
}
