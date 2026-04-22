import static java.lang.IO.*;
void main() {
    IO.print("Digite um valor entre 1 e 9: ");
    int varN  = Integer.parseInt(readln("digite um número:"));

    if(varN >= 1 && varN<= 9) {
        print("O valor está na faixa!!!");
    }else {
        print("O valor está fora da faixa!!");
    }
}