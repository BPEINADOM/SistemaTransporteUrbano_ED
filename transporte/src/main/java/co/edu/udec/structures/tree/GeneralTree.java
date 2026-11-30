package co.edu.udec.structures.tree;

import java.util.ArrayList;
import java.util.List;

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

            if (result != 1) {
                return result;
            }
        }

        return -1;

    }
    
}
