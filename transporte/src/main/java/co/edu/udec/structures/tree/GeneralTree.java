package co.edu.udec.structures.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

import co.edu.udec.model.ElementoJerarquico;

public class GeneralTree {

    // Nodo principal del arbol
    private TreeNode root;

    // Inicializar el arbol con un elemento raiz
    public GeneralTree(ElementoJerarquico rootData) {
        this.root = new TreeNode(rootData);
    }

    // Obtiene el nodo raiz del arbol
    public TreeNode getRoot() {
        return root;
    }

    // Inserta un elemento como hijo de otro nodo existente
    public boolean insertar(ElementoJerarquico data, String parentId) {

        TreeNode parent = buscarNodo(parentId);

        if (parent == null) {
            return false;
        }

        if (buscarNodo(data.getId()) != null) {
            return false;
        }

        // Crea el nodo y lo agrega como hijo del padre
        TreeNode newNode = new TreeNode(data);
        parent.addChild(newNode);

        return true;
    }

    // Busca un elemento en todo el arbol mediante su identificador 
    public ElementoJerarquico buscar(String id) {

        TreeNode node = buscarNodo(id);

        // Si el nodo existe devuelve el elemento que almacena
        return node != null ? node.getData() : null;
    }

    // Recurre recursivamente el arbol para localizar un nodo
    private TreeNode buscarNodo(String id) {
        return buscarNodoRecursivo(root, id);
    }

    // Realizar la busqueda desde un nodo determinado
    private TreeNode buscarNodoRecursivo(TreeNode current, String id) {

        if (current.getData().getId().equals(id)) {
            return current;
        }

        // Busca el identificador entre los hijos del nodo actual
        for (TreeNode child : current.getChildren()) {

            TreeNode result = buscarNodoRecursivo(child, id);

            // Si se encontro en alguna rama, devuelve el resultado
            if (result != null) {
                return result;
            }

        }

        // Si ninguna rama contiene el identificador, no existe
        return null;
    }

    // Modifica el elemento almacenado en un noto existente
    public boolean modificar(String id, ElementoJerarquico newData) {

        TreeNode node = buscarNodo(id);

        // Comprueba que el nodo exista y que el nuevo dato tenga el mismo identificador
        if (node == null || newData == null || !id.equals(newData.getId())) {
            return false;
        }

        node.setData(newData);

        return true;

    }

    // Elimina un elemento del arbol si no tiene hijos
    public boolean eliminar(String id) {

        // No podemos eliminar la raiz
        if (root.getData().getId().equals(id)) {
            return false;
        }

        TreeNode node = buscarNodo(id);

        // Comprueba que el nodo exista y no tenga hijos
        if (node == null || node.hasChildren()) {
            return false;
        }

        TreeNode parent = obtenerPadreNodo(root, id);

        return parent != null && parent.removeChild(node);
    }

    // Busca recursivamente al padre de un nodo
    private TreeNode obtenerPadreNodo(TreeNode current, String id) {

        for (TreeNode child : current.getChildren()) {

            // Si uno de los hijos coincide, el nodo actual es su padre
            if (child.getData().getId().equals(id)) {
                return current;
            }

            TreeNode result = obtenerPadreNodo(child, id);

            if (result != null) {
                return result;
            }
        }

        return null;
    }

    // Obtiene los elementos hijos de un nodo consultado
    public List<ElementoJerarquico> obtenerHijos(String id) {

        TreeNode node = buscarNodo(id);

        List<ElementoJerarquico> children = new ArrayList<>();

        // Si el nodo existe obtiene los datos de sus hijos
        if (node != null) {
            for (TreeNode child : node.getChildren()) {
                children.add(child.getData());
            }
        }

        return children;

    }

    // Obtiene el elemento padre de un nodo
    public ElementoJerarquico obtenerPadre(String id) {

        if (root.getData().getId().equals(id)) {
            return null;
        }

        TreeNode parent = obtenerPadreNodo(root, id);

        return parent != null ? parent.getData() : null;

    }

    // Calcula el nivel de un elemento dentro del arbol
    public int obtenerNivel(String id) {
        return obtenerNivelRecursivo(root, id, 0);
    }

    // Realiza la busqueda recursiva del nivel de un elemento
    private int obtenerNivelRecursivo(TreeNode current, String id, int level) {

        if (current.getData().getId().equals(id)) {
            return level;
        }

        // Busca el elemento en los hijos
        for (TreeNode child : current.getChildren()) {

            int result = obtenerNivelRecursivo(child, id, level + 1);

            if (result != -1) {
                return result;
            }
        }

        return -1;

    }
    
    // Calcula la altura del arbol general
    public int obtenerAltura() {
        return obtenerAlturaRecursiva(root);
    }

    // Calcula recursivamente la altura de un nodo
    private int obtenerAlturaRecursiva(TreeNode current) {

        if (!current.hasChildren()) {
            return 0;
        }

        int maxAltura = 0;

        // Calcula la altura de cada hijo
        for (TreeNode child : current.getChildren()) {

            int alturaHijo = obtenerAlturaRecursiva(child);

            if (alturaHijo > maxAltura) {
                maxAltura = alturaHijo;
            }

        }

        return maxAltura + 1;

    }

    // Realiza un recorrido DFS en preorden
    public List<ElementoJerarquico> recorridoDFS() {

        List<ElementoJerarquico> resultado = new ArrayList<>();

        recorridoDFSRecursivo(root, resultado);

        return resultado;

    }

    // Implementa el recorrido DFS mediante recursividad
    private void recorridoDFSRecursivo(TreeNode current, List<ElementoJerarquico> resultado) {

        resultado.add(current.getData());

        for (TreeNode child : current.getChildren()) {
            recorridoDFSRecursivo(child, resultado);
        }

    }

    // Realiza un recorrido BFS por niveles
    public List<ElementoJerarquico> recorridoBFS() {

        List<ElementoJerarquico> resultado = new ArrayList<>();

        // La cola almacena los nodos pendientes de visitar
        Queue<TreeNode> cola = new ArrayDeque<>();

        cola.offer(root);

        // El recorrido continua mientras existan nodos pendientes
        while (!cola.isEmpty()) {

            TreeNode current = cola.poll();

            resultado.add(current.getData());

            // Agrega todos sus hijos al final de la cola
            for (TreeNode child : current.getChildren()) {
                cola.offer(child);
            }
        }

        return resultado;

    }

    // Muestra la estructura completa del arbol en consola
    public void mostrarArbol() {

        if (root == null) {
            System.out.println("El arbol esta vacio");
            return;
        }

        // Imprime el elemento raiz sin ramificaciones
        System.out.println(root.getData().getNombre());

        mostrarArbolRecursivo(root, "");

    }

    // Construye recursivamente la representacion visual del arbol
    private void mostrarArbolRecursivo(TreeNode current, String prefix) {

        List<TreeNode> children = current.getChildren();

        // Recorre los hijos para representar cada ramificacion
        for (int i = 0; i < children.size(); i++) {
            
            TreeNode child = children.get(i);

            boolean isLast = (i == children.size() - 1);

            // Selecciona el simbolo correspondiente
            String connector = isLast ? "└── " : "├── ";

            System.out.println(prefix + connector + child.getData().getNombre());

            // Determina la indentacion de los siguientes niveles
            String newPrefix = prefix + (isLast ? "    " : "│   ");

            mostrarArbolRecursivo(child, newPrefix);

        }
        
    }
}
