package org.example;


public class Main {
    public static void main(String[] args) {
        // 1. Instancias de objetos
        // Deben de cambiar estos objetos, creen los propios suyos, estos estan de referencia.

        Categoria animeCat = new Categoria("Manga y Anime", 50, 9.5);
        Categoria arteCat = new Categoria("Ilustración Digital", 30, 8.0);

        Cosplayer cosplayer1 = new Cosplayer("Luis", "Chile", 20, 5, EstiloCosplay.ANIME);
        Artista artista1 = new Artista("Camila", "México", 22, "Wacom Intuos", 3);

        Agrupacion comunidadAnime = new Agrupacion("Team Otaku UFRO", animeCat);
        Panel panelPrincipal = new Panel(animeCat, "15:30 hrs");

        // --- SECCIÓN DE PRUEBAS ---
        // Ej: agregar personas a categorías, meter miembros a la agrupación, montar el panel y llamar a mostrarInformacion().

        //Primero se agregan los miembros a la comunidad:
        comunidadAnime.agregarMiembro(cosplayer1);
        comunidadAnime.agregarMiembro(artista1);
        System.out.println();

        //Después se asigna la categoría a cada miembro de la comunidad:
        cosplayer1.agregarCategoria(animeCat);
        artista1.agregarCategoria(arteCat);
        System.out.println();

        //Después se agregan panelistas a la lista
        panelPrincipal.agregarPanelista(comunidadAnime);
        panelPrincipal.agregarPanelista(artista1);
        System.out.println();

        //Aquí se visualiza la información de cada miembro:
        System.out.println("-- Info de los miembros --");
        cosplayer1.mostrarInformacion();
        artista1.mostrarInformacion();
        System.out.println();

        //También se muestra la información de la comunidad:
        System.out.println("-- Info de la comunidad --");
        comunidadAnime.mostrarInformacion();
        System.out.println();

        //Además se muestra la información del panelista:
        System.out.println("-- Info del panelista --");
        panelPrincipal.mostrarInformacion();
        System.out.println();

    }
}