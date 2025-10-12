/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package table;

import domen.Kombinacija;
import java.util.LinkedList;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ognjen
 */
public class TableKlijent extends AbstractTableModel {

    public List<Kombinacija> kombinacije = new LinkedList<>();

    public String[] columns = {"RB", "kombinacija", "pogodjeni", "promaseni"};

    public TableKlijent(List<Kombinacija> kombinacije) {
        this.kombinacije = kombinacije;
    }

    public TableKlijent() {

    }

    @Override
    public int getRowCount() {
        if (kombinacije == null) {
            return 0;
        }
        return kombinacije.size();
    }

    @Override
    public int getColumnCount() {
        return columns.length;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        Kombinacija k = kombinacije.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return k.getRb();
            case 1:
                return k.getBroj1() + "-" + k.getBroj2() + "-" + k.getBroj3() + "-" + k.getBroj4();
            case 2:
                return k.getPogodjeni();
            case 3:
                return k.getNisuPogodjeni();
            default:
                throw new AssertionError();
        }
    }

    @Override
    public String getColumnName(int column) {
        String[] columns = {"rb", "kombinacija", "pogodjeni", "pogodjeni ali ne namestu", "Pol"};
        return columns[column];
    }

}
