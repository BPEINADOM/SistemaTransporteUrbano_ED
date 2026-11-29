package co.edu.udec.structures.tree;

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
}
