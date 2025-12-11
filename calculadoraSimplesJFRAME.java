import java.text.DecimalFormat;
import javax.swing.JTextField;

private void btnCalcularActionPerformed(java.awt.event.ActionEvent evt) {                                            
       double Valor01 = Double.parseDouble(txtValor01.getText());
       double Valor02 = Double.parseDouble(txtValor02.getText());
       int Operacao = cbOperacao.getSelectedIndex();
       double calculo;
       String Resultado = "";
       DecimalFormat df = new DecimalFormat("#.00");
       
       
       switch(Operacao){
           case 0:
               //Soma
               calculo = Valor01 + Valor02;
               Resultado = ""+calculo;
               break;
           case 1:
               //Subtração
               calculo = Valor01 - Valor02;
               Resultado = ""+calculo;
               break;
           case 2: 
               //divisao
               calculo = Valor01 / Valor02;
               Resultado = ""+calculo;
               break;
           case 3:
               //multiplicacao
               calculo = Valor01 * Valor02;
               Resultado = ""+calculo;
               break;
       }
       lblResultado.setText(Resultado);