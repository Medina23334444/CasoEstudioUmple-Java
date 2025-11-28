/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/


import java.util.*;

// line 43 "model.ump"
// line 96 "model.ump"
public class ArchivoHTML extends Documento
{

  //------------------------
  // ENUMERATIONS
  //------------------------

  public enum Herramienta { WAVE, EPUBCHECK }

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //ArchivoHTML Attributes
  private String etiquetasSemanticas;
  private String nivelAccesibilidad;
  private int cantidadEtiquetas;
  private String lenguajeHTML;

  //ArchivoHTML Associations
  private List<ValidadorAccesibilidad> validadorAccesibilidads;
  private ConversorFormato conversorFormato;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public ArchivoHTML(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aEtiquetasSemanticas, String aNivelAccesibilidad, int aCantidadEtiquetas, String aLenguajeHTML, ConversorFormato aConversorFormato)
  {
    super(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado);
    etiquetasSemanticas = aEtiquetasSemanticas;
    nivelAccesibilidad = aNivelAccesibilidad;
    cantidadEtiquetas = aCantidadEtiquetas;
    lenguajeHTML = aLenguajeHTML;
    validadorAccesibilidads = new ArrayList<ValidadorAccesibilidad>();
    boolean didAddConversorFormato = setConversorFormato(aConversorFormato);
    if (!didAddConversorFormato)
    {
      throw new RuntimeException("Unable to create archivoHTML due to conversorFormato. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setEtiquetasSemanticas(String aEtiquetasSemanticas)
  {
    boolean wasSet = false;
    etiquetasSemanticas = aEtiquetasSemanticas;
    wasSet = true;
    return wasSet;
  }

  public boolean setNivelAccesibilidad(String aNivelAccesibilidad)
  {
    boolean wasSet = false;
    nivelAccesibilidad = aNivelAccesibilidad;
    wasSet = true;
    return wasSet;
  }

  public boolean setCantidadEtiquetas(int aCantidadEtiquetas)
  {
    boolean wasSet = false;
    cantidadEtiquetas = aCantidadEtiquetas;
    wasSet = true;
    return wasSet;
  }

  public boolean setLenguajeHTML(String aLenguajeHTML)
  {
    boolean wasSet = false;
    lenguajeHTML = aLenguajeHTML;
    wasSet = true;
    return wasSet;
  }

  public String getEtiquetasSemanticas()
  {
    return etiquetasSemanticas;
  }

  public String getNivelAccesibilidad()
  {
    return nivelAccesibilidad;
  }

  public int getCantidadEtiquetas()
  {
    return cantidadEtiquetas;
  }

  public String getLenguajeHTML()
  {
    return lenguajeHTML;
  }
  /* Code from template association_GetMany */
  public ValidadorAccesibilidad getValidadorAccesibilidad(int index)
  {
    ValidadorAccesibilidad aValidadorAccesibilidad = validadorAccesibilidads.get(index);
    return aValidadorAccesibilidad;
  }

  public List<ValidadorAccesibilidad> getValidadorAccesibilidads()
  {
    List<ValidadorAccesibilidad> newValidadorAccesibilidads = Collections.unmodifiableList(validadorAccesibilidads);
    return newValidadorAccesibilidads;
  }

  public int numberOfValidadorAccesibilidads()
  {
    int number = validadorAccesibilidads.size();
    return number;
  }

  public boolean hasValidadorAccesibilidads()
  {
    boolean has = validadorAccesibilidads.size() > 0;
    return has;
  }

  public int indexOfValidadorAccesibilidad(ValidadorAccesibilidad aValidadorAccesibilidad)
  {
    int index = validadorAccesibilidads.indexOf(aValidadorAccesibilidad);
    return index;
  }
  /* Code from template association_GetOne */
  public ConversorFormato getConversorFormato()
  {
    return conversorFormato;
  }
  /* Code from template association_MinimumNumberOfMethod */
  public static int minimumNumberOfValidadorAccesibilidads()
  {
    return 0;
  }
  /* Code from template association_AddManyToOne */
  public ValidadorAccesibilidad addValidadorAccesibilidad(Herramienta aHerramienta, String aResultado, LocalDate aFechaValidacion, ConversorFormato aConversorFormato)
  {
    return new ValidadorAccesibilidad(aHerramienta, aResultado, aFechaValidacion, this, aConversorFormato);
  }

  public boolean addValidadorAccesibilidad(ValidadorAccesibilidad aValidadorAccesibilidad)
  {
    boolean wasAdded = false;
    if (validadorAccesibilidads.contains(aValidadorAccesibilidad)) { return false; }
    ArchivoHTML existingArchivoHTML = aValidadorAccesibilidad.getArchivoHTML();
    boolean isNewArchivoHTML = existingArchivoHTML != null && !this.equals(existingArchivoHTML);
    if (isNewArchivoHTML)
    {
      aValidadorAccesibilidad.setArchivoHTML(this);
    }
    else
    {
      validadorAccesibilidads.add(aValidadorAccesibilidad);
    }
    wasAdded = true;
    return wasAdded;
  }

  public boolean removeValidadorAccesibilidad(ValidadorAccesibilidad aValidadorAccesibilidad)
  {
    boolean wasRemoved = false;
    //Unable to remove aValidadorAccesibilidad, as it must always have a archivoHTML
    if (!this.equals(aValidadorAccesibilidad.getArchivoHTML()))
    {
      validadorAccesibilidads.remove(aValidadorAccesibilidad);
      wasRemoved = true;
    }
    return wasRemoved;
  }
  /* Code from template association_AddIndexControlFunctions */
  public boolean addValidadorAccesibilidadAt(ValidadorAccesibilidad aValidadorAccesibilidad, int index)
  {  
    boolean wasAdded = false;
    if(addValidadorAccesibilidad(aValidadorAccesibilidad))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfValidadorAccesibilidads()) { index = numberOfValidadorAccesibilidads() - 1; }
      validadorAccesibilidads.remove(aValidadorAccesibilidad);
      validadorAccesibilidads.add(index, aValidadorAccesibilidad);
      wasAdded = true;
    }
    return wasAdded;
  }

  public boolean addOrMoveValidadorAccesibilidadAt(ValidadorAccesibilidad aValidadorAccesibilidad, int index)
  {
    boolean wasAdded = false;
    if(validadorAccesibilidads.contains(aValidadorAccesibilidad))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfValidadorAccesibilidads()) { index = numberOfValidadorAccesibilidads() - 1; }
      validadorAccesibilidads.remove(aValidadorAccesibilidad);
      validadorAccesibilidads.add(index, aValidadorAccesibilidad);
      wasAdded = true;
    } 
    else 
    {
      wasAdded = addValidadorAccesibilidadAt(aValidadorAccesibilidad, index);
    }
    return wasAdded;
  }
  /* Code from template association_SetOneToMany */
  public boolean setConversorFormato(ConversorFormato aConversorFormato)
  {
    boolean wasSet = false;
    if (aConversorFormato == null)
    {
      return wasSet;
    }

    ConversorFormato existingConversorFormato = conversorFormato;
    conversorFormato = aConversorFormato;
    if (existingConversorFormato != null && !existingConversorFormato.equals(aConversorFormato))
    {
      existingConversorFormato.removeArchivoHTML(this);
    }
    conversorFormato.addArchivoHTML(this);
    wasSet = true;
    return wasSet;
  }

  public void delete()
  {
    for(int i=validadorAccesibilidads.size(); i > 0; i--)
    {
      ValidadorAccesibilidad aValidadorAccesibilidad = validadorAccesibilidads.get(i - 1);
      aValidadorAccesibilidad.delete();
    }
    ConversorFormato placeholderConversorFormato = conversorFormato;
    this.conversorFormato = null;
    if(placeholderConversorFormato != null)
    {
      placeholderConversorFormato.removeArchivoHTML(this);
    }
    super.delete();
  }


  public String toString()
  {
    return super.toString() + "["+
            "etiquetasSemanticas" + ":" + getEtiquetasSemanticas()+ "," +
            "nivelAccesibilidad" + ":" + getNivelAccesibilidad()+ "," +
            "cantidadEtiquetas" + ":" + getCantidadEtiquetas()+ "," +
            "lenguajeHTML" + ":" + getLenguajeHTML()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "conversorFormato = "+(getConversorFormato()!=null?Integer.toHexString(System.identityHashCode(getConversorFormato())):"null");
  }
}