import greenfoot.*;  // (World, Actor, GreenfootImage, Greenfoot and MouseInfo)

/**
 * My world is a new planet where fruits fall from the sky.
 * An explorer arrives there and some animals live on it.
 *
 * @author Hugo Valera
 * @version alfa 2
 */
public class FruitPlanet extends World
{

    /**
     * Constructor for objects of class FruitPlanet.
     *
     */
    public FruitPlanet()
    {
        // Create a new world with 600x400 cells with a cell size of 1x1 pixels.
        super(600, 400, 1);
        addObject(new Explorer(), 300, 200);

        // Ahora la fila se crea llamando al metodo, y lo podemos reutilizar
        crearFila(6, 40, "tortuga");    // 6 tortugas arriba del todo
        crearFila(5, 100, "rana");      // 5 ranas arriba
        crearFila(4, 320, "tortuga");   // 4 tortugas abajo
    }

    /**
     * Crea una fila de animales, todos a la misma distancia (como una fila de soldados).
     *
     * @param numero  cuantos animales queremos en la fila
     * @param y       la altura a la que se pone la fila
     * @param tipo    el animal que queremos: "rana" o "tortuga"
     */
    public void crearFila(int numero, int y, String tipo)
    {
        int distancia = getWidth() / (numero + 1);   // ancho del mundo entre los huecos
        for (int i = 1; i <= numero; i++) {
            int x = i * distancia;
            if (tipo.equals("rana")) {
                addObject(new Frog(), x, y);
            } else if (tipo.equals("tortuga")) {
                addObject(new Turtle(), x, y);
            }
        }
    }
}
