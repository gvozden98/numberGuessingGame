/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package table;

import domen.Kombinacija;
import java.util.List;
import javax.swing.table.AbstractTableModel;

/**
 *
 * @author Ognjen
 */
public class TableKlijent extends AbstractTableModel {

    int rb = 1;
    public List<Kombinacija> kombinacije;

    public String[] columns = {"RB", "kombinacija", "pogodjeni", "promaseni"};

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

}
