package co.edu.udistrital.bean;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;

import jakarta.enterprise.context.RequestScoped;
import jakarta.inject.Named;

import co.edu.udistrital.model.Aspirante;
import co.edu.udistrital.model.ProgAcad;
import co.edu.udistrital.dao.AspiranteDAO;
import co.edu.udistrital.dao.ProgAcadDAO;

@Named("asp")
@RequestScoped
public class AspiranteBean implements Serializable {

    private static final long serialVersionUID = 1L;

    private Aspirante dto = new Aspirante();

    private ArrayList<Aspirante> listaAs = AspiranteDAO.lista_A;
    private ArrayList<ProgAcad> listaPa = ProgAcadDAO.lista_P;

    public AspiranteBean() {
        ProgAcadDAO.cargaDatos(); // 🔥 ESTE es el método correcto
    }

    // 🔥 MÉTODO REGISTRAR (CLAVE)
    public void registrar() {

        // Fecha automática
        dto.setFecha_reg(LocalDate.now());

        // 🔥 Ajuste del programa seleccionado
        if (dto.getPro_acad() != null) {
            int cod = dto.getPro_acad().getCod();

            for (ProgAcad p : listaPa) {
                if (p.getCod() == cod) {
                    dto.setPro_acad(p);
                    break;
                }
            }
        }

        // Guardar en lista
        listaAs.add(dto);

        System.out.println("Registrado: " + dto);

        // Limpiar formulario
        dto = new Aspirante();
    }

    // GETTERS Y SETTERS
    public Aspirante getDto() {
        return dto;
    }

    public void setDto(Aspirante dto) {
        this.dto = dto;
    }

    public ArrayList<Aspirante> getListaAs() {
        return listaAs;
    }

    public ArrayList<ProgAcad> getListaPa() {
        return listaPa;
    }
}