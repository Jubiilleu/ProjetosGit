package Stream;

import java.io.*;
import java.util.*;

public class GerenciadorDeProdutos {
    private static final String txt = "Produtos.txt";
    private static final String bin = "Produtos.dat";
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        List<Produtos> produtos = new ArrayList<>();

        System.out.println("===== CADASTRO DE PRODUTOS =====");
        System.out.print("Quantos produtos deseja cadastrar: ");
        int qtd = sc.nextInt();
        sc.nextLine();

        for(int i = 0; i<qtd; i++){
            System.out.println("Produto: ");
            String nome = sc.nextLine();

            System.out.println("Preço: R$ ");
            double preco = sc.nextDouble();

            System.out.println("Quantidade no estoque: ");
            int quantidade = sc.nextInt();

            produtos.add(new Produtos(nome, preco, quantidade));
        }

        //Salvando arquivo txt
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(txt))){
            for (Produtos p : produtos){
                bw.write(p.toString());
                bw.newLine();
            }
        } catch (IOException e) {
            System.out.println("Erro ao salvar txt: "+e.getMessage());
        }
        //Lendo arquivo txt
        System.out.println("\n===== Conteúdo do arquivo txt =====");
        try (BufferedReader br = new BufferedReader(new FileReader(txt))) {
            String linha;
            while ((linha=br.readLine()) != null) {
                System.out.println(linha);
            }
        } catch (Exception e) {
            System.out.println("Erro ao ler txt: "+e.getMessage());
        }

        //Salvando arquivo binário
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(bin))) {
            oos.writeObject(produtos);
        } catch (IOException e) {
            System.out.println("Erro ao salvar dat: "+ e.getMessage());
        }

        System.out.println("\n===== Conteúdo do arquivo binário =====");
        try(ObjectInputStream ois = new ObjectInputStream(new FileInputStream(bin))){
            List<Produtos> produtosLidos = (List<Produtos>) ois.readObject();
                produtosLidos.forEach(System.out::println);
        } catch(IOException | ClassNotFoundException e){
            System.out.println("Erro ao ler dat: "+e.getMessage());
        }
    }
}
