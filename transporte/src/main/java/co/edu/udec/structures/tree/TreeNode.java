package co.edu.udec.structures.tree;

import java.util.ArrayList;
import java.util.List;

import co.edu.udec.model.ElementoJerarquico;

/**
 * Representa un nodo dentro del Arbol general.
 *
 * Cada nodo almacena un elemento jerArquico y una lista
 * de nodos hijos que dependen de el.
 */

public class TreeNode {

    // Elemento que almacena el nodo
    private ElementoJerarquico data;
    
    // Lista de nodos hijos
    private List<TreeNode> children;
    
    // Crear un nodo con un elemento jerarquico
    public TreeNode(ElementoJerarquico data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    public ElementoJerarquico getData() {
        return data;
    }

    public void setData(ElementoJerarquico data) {
        this.data = data;
    }

    public List<TreeNode> getChildren() {
        return children;
    }

    // Agregar un nodo hijo a la lista de hijos
    public void addChill(TreeNode child) {
        children.add(child);
    }

    // Elimina un nodo hijo de la lista
    public boolean removeChill(TreeNode child) {
        return children.remove(child);
    }

    // Comprueba si el nodo tiene hijos
    public boolean hasChildren() {
        return !children.isEmpty();
    }
}
