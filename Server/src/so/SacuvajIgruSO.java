/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package so;

import domen.Igra;

/**
 *
 * @author Ognjen
 */
public class SacuvajIgruSO extends AbstractSO {

    Igra igra;

    public SacuvajIgruSO() throws Exception {
        super();
    }

    public SacuvajIgruSO(Igra igra) throws Exception {
        super();
        this.igra = igra;
    }

    @Override
    public void validate(Object obj) throws Exception {
    }

    @Override
    public void executeOperation(Object obj) throws Exception {
        dbbr.sacuvajIgru((Igra) obj);
    }

}
