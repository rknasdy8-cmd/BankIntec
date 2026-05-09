package Principale;

import Entites.*;

import java.util.Date;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        System.out.printf("Hello and welcome!");
//declaration des objet
        Compte L1 = new Compte(05,9034,new Date(),new Date());
        Compte L2 = new Compte(06,6000,new Date(),new Date());
        Compte L3 = new Compte(07,2345,new Date(),new Date());
        Compte L4 = new Compte(18,100045,new Date(),new Date());
        Compte L5 = new Compte(19,9345,new Date(),new Date());
        System.out.println(L1.toString());
        System.out.println(L2.toString());
        System.out.println(L3.toString());
        System.out.println(L4.toString());
        System.out.println(L5.toString());
        CompteEpargne LE1 = new CompteEpargne(12,5634,new Date(),new Date());
        CompteEpargne LE2= new CompteEpargne(05,2004,new Date(),new Date());
        CompteEpargne LE3 = new CompteEpargne(05,1034,new Date(),new Date());
        CompteEpargne LE4 = new CompteEpargne(05,90000,new Date(),new Date());
        CompteEpargne LE5 = new CompteEpargne(05,6234,new Date(),new Date());
        System.out.println(LE1.toString());
        System.out.println(LE2.toString());
        System.out.println(LE3.toString());
        System.out.println(LE4.toString());
        System.out.println(LE5.toString());
        CompteSimple LS1 = new CompteSimple(12,2634,new Date(),new Date());
        CompteSimple LS2= new CompteSimple(05,1034,new Date(),new Date());
        CompteSimple LS3 = new CompteSimple(05,1334,new Date(),new Date());
        CompteSimple LS4 = new CompteSimple(05,50000,new Date(),new Date());
        CompteSimple LS5 = new CompteSimple(05,4204,new Date(),new Date());
        System.out.println(LS1.toString());
        System.out.println(LS2.toString());
        System.out.println(LS3.toString());
        System.out.println(LS4.toString());
        System.out.println(LS5.toString());
        ComptePayant LP1 = new ComptePayant(12,1000,new Date(),new Date());
        ComptePayant LP2= new ComptePayant(05,500,new Date(),new Date());
        ComptePayant LP3 = new ComptePayant(05,2034,new Date(),new Date());
        ComptePayant LP4 = new ComptePayant(05,60000,new Date(),new Date());
        ComptePayant LP5 = new ComptePayant(05,4000,new Date(),new Date());
        System.out.println(LP1.toString());
        System.out.println(LP2.toString());
        System.out.println(LP3.toString());
        System.out.println(LP4.toString());
        System.out.println(LP5.toString());

        Personne P1 = new Personne(  12,"diarra","Aly",14,"bko","54554121",new Date(),new Date(),new Date());
        Personne P2 = new Personne(  12,"Sanogo","Fatoumata Napory",20,"bko","77225640",new Date(),new Date(),new Date());
        Personne P3 = new Personne(  12,"Sidibe","kadidiatou",16,"bko","7700000",new Date(),new Date(),new Date());
        Personne P4 = new Personne(  12,"SOMBORO","Ere Laurent",19,"bko","91524581",new Date(),new Date(),new Date());
        Personne P5 = new Personne(  12,"Tolofoudie","oumou",18,"bko","23156897",new Date(),new Date(),new Date());
        System.out.println(P1.toString());
        System.out.println(P2.toString());
        System.out.println(P3.toString());
        System.out.println(P4.toString());
        System.out.println(P5.toString());








    }
}
