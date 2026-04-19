package org.example;

public class Main {
    public static void main(String[] args) {

        //    Zadanie 1. Stworz petle która dla wszystkich liczb dwucyfrowych wypisze te których cyfra dziesiątek jest większa niż cyfra jedności. np: 91 bo 9 > 1.
//            (W tym zadaniu najlepiej wykorzystać dzielenie i dzielenie z resztą!


        int dziesiatki;

        int jednosci;


        for (int i = 10; i <= 99; i++) {

            dziesiatki = i / 10;
            jednosci = i % 10;

            if (dziesiatki > jednosci) {

                System.out.println(i);

            }
        }


        System.out.println();
        System.out.println();


        //    Zadanie 2. Stworz tablice liczb całkowitych (ile chcesz elementów i jak chcesz) następnie:
        //- wypisz wszystkie elementy tablicy od pierwszego do ostatniego w jednej linii
        //- wypisz wszystkie elementy tablicy od ostatniego do pierwszego w jednej linii
        //- wypisz największy element
        //- wypisz najmniejszy element
        //- wypisz sumę elemetów
        //- wypisz medianę elementów tablicy

        int[] liczby = {10, 20, 30, 40, 50};

        for (int i = 0; i < liczby.length; i++) {
            System.out.print(liczby[i]);
        }

        System.out.println();

        for (int i = liczby.length - 1; i >= 0; i--) {
            System.out.print(liczby[i]);
        }

        System.out.println();

        int najwiekszyElement = liczby[0];

        for (int i = 0; i < liczby.length; i++) {
            if (liczby[i] > najwiekszyElement) {
                najwiekszyElement = liczby[i];
            }
        }

        System.out.println(najwiekszyElement);

        int najmniejszyElement = liczby[0];

        for (int i = 0; i < liczby.length; i++) {
            if (liczby[i] < najmniejszyElement) {
                najmniejszyElement = liczby[i];
            }
        }

        System.out.println(najmniejszyElement);

        int sumaElementow = 0;

        for (int i = 0; i < liczby.length; i++) {
            sumaElementow += liczby[i];
        }

        System.out.println(sumaElementow);

        for (int indeks = 0; indeks < liczby.length; indeks++) {

            for (int i = 0; i < liczby.length - 1; i++) {

                if (liczby[i] > liczby[i + 1]) {

                    int xd = liczby[i];
                    liczby[i] = liczby[i + 1];
                    liczby[i + 1] = xd;
                }
            }
        }

        boolean parzyste;

        parzyste = liczby.length % 2 == 0;

        int indeksMediana = liczby.length / 2;

        if (parzyste) {

            int wynikParzyste;
            wynikParzyste = (liczby[indeksMediana] + liczby[indeksMediana - 1]) / 2;
            System.out.println(wynikParzyste);

        } else {

            System.out.println(liczby[indeksMediana]);
        }

        System.out.println();
        System.out.println();

        //    Zadanie 3. Stwórz dwie tablice liczb calkowitych (ile elementów chcesz i jak chcesz)
        //    a następnie wypisz wszystkie liczby które występują w obu tablicach.
        //    np: {1,2,3,4} , {1,4,5,6} powinno wypisać {1,4}

        int[] numbers1 = {10, 11, 12, 13, 14, 15};
        int[] numbers2 = {11, 12, 13, 14};

        for (int i = 0; i < numbers1.length; i++) {
            for (int indeks = 0; indeks < numbers2.length; indeks++) {
                if (numbers1[i] == numbers2[indeks]) {
                    System.out.println(numbers1[i]);
                }
            }
        }

        System.out.println();
        System.out.println();

        //    Zadanie 4.
        //    Stworz sobie tablice 10-20 imion
        //            Następnie
        //- znajdz najdluzsze oraz najkrotsze imie
        //- wypisz ilosc imion zenskich (to takie które się kończą na literke "a")
        //- jaki % calości stanowią imiona żeńskie

        String[] imiona = {"Anna", "Kasia", "Piotr", "Marek", "Ola", "Karolina", "Maja", "Jakub", "Tomasz", "Alicja", "Magda", "Krzysztof"};

        String najdluzsze = imiona[0];
        String najkrotsze = imiona[0];


        for (int i = 0; i < imiona.length; i++) {
            if (imiona[i].length() > najdluzsze.length()) {
                najdluzsze = imiona[i];
            }
        }

        for (int i = 0; i < imiona.length; i++) {
            if (imiona[i].length() < najkrotsze.length()) {
                najkrotsze = imiona[i];
            }
        }

        System.out.println(najdluzsze);
        System.out.println(najkrotsze);

        System.out.println();
        System.out.println();


        int licznik = 0;

        for (int i = 0; i < imiona.length; i++) {
            if (imiona[i].charAt(imiona[i].length() - 1) == 'a') {
                licznik++;
            }
        }

        System.out.println(licznik);

        System.out.println();
        System.out.println();

        System.out.println(imiona.length);

        double procentZenskich = (licznik * 100.0) / imiona.length;

        System.out.println(procentZenskich);

    }
}