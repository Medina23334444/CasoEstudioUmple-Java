/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/


import java.util.*;

// line 54 "model.ump"
// line 104 "model.ump"
public class ValidadorAccesibilidad
{

  //------------------------
  // ENUMERATIONS
  //------------------------

  public enum Herramienta { WAVE, EPUBCHECK }

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //ValidadorAccesibilidad Attributes
  private Herramienta herramienta;
  private String resultado;
  private LocalDate fechaValidacion;

  //ValidadorAccesibilidad Associations
  private List<ArchivoEPUB> archivoEPUBs;
  private ArchivoHTML archivoHTML;
  private ConversorFormato conversorFormato;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public ValidadorAccesibilidad(Herramienta aHerramienta, String aResultado, LocalDate aFechaValidacion, ArchivoHTML aArchivoHTML, ConversorFormato aConversorFormato)
  {
    herramienta = aHerramienta;
    resultado = aResultado;
    fechaValidacion = aFechaValidacion;
    archivoEPUBs = new ArrayList<ArchivoEPUB>();
    boolean didAddArchivoHTML = setArchivoHTML(aArchivoHTML);
    if (!didAddArchivoHTML)
    {
      throw new RuntimeException("Unable to create validadorAccesibilidad due to archivoHTML. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    boolean didAddConversorFormato = setConversorFormato(aConversorFormato);
    if (!didAddConversorFormato)
    {
      throw new RuntimeException("Unable to create validadorAccesibilidad due to conversorFormato. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setHerramienta(Herramienta aHerramienta)
  {
    boolean wasSet = false;
    herramienta = aHerramienta;
    wasSet = true;
    return wasSet;
  }

  public boolean setResultado(String aResultado)
  {
    boolean wasSet = false;
    resultado = aResultado;
    wasSet = true;
    return wasSet;
  }

  public boolean setFechaValidacion(LocalDate aFechaValidacion)
  {
    boolean wasSet = false;
    fechaValidacion = aFechaValidacion;
    wasSet = true;
    return wasSet;
  }

  public Herramienta getHerramienta()
  {
    return herramienta;
  }

  public String getResultado()
  {
    return resultado;
  }

  public LocalDate getFechaValidacion()
  {
    return fechaValidacion;
  }
  /* Code from template association_GetMany */
  public ArchivoEPUB getArchivoEPUB(int index)
  {
    ArchivoEPUB aArchivoEPUB = archivoEPUBs.get(index);
    return aArchivoEPUB;
  }

  public List<ArchivoEPUB> getArchivoEPUBs()
  {
    List<ArchivoEPUB> newArchivoEPUBs = Collections.unmodifiableList(archivoEPUBs);
    return newArchivoEPUBs;
  }

  public int numberOfArchivoEPUBs()
  {
    int number = archivoEPUBs.size();
    return number;
  }

  public boolean hasArchivoEPUBs()
  {
    boolean has = archivoEPUBs.size() > 0;
    return has;
  }

  public int indexOfArchivoEPUB(ArchivoEPUB aArchivoEPUB)
  {
    int index = archivoEPUBs.indexOf(aArchivoEPUB);
    return index;
  }
  /* Code from template association_GetOne */
  public ArchivoHTML getArchivoHTML()
  {
    return archivoHTML;
  }
  /* Code from template association_GetOne */
  public ConversorFormato getConversorFormato()
  {
    return conversorFormato;
  }
  /* Code from template association_MinimumNumberOfMethod */
  public static int minimumNumberOfArchivoEPUBs()
  {
    return 0;
  }
  /* Code from template association_AddManyToOne */
  public ArchivoEPUB addArchivoEPUB(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aMetadatosAccesibilidad, String aEsquemaValidacion, boolean aIncluyeNavegacion, String aRecursosIncluidos, ConversorFormato aConversorFormato)
  {
    return new ArchivoEPUB(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado, aMetadatosAccesibilidad, aEsquemaValidacion, aIncluyeNavegacion, aRecursosIncluidos, this, aConversorFormato);
  }

  public boolean addArchivoEPUB(ArchivoEPUB aArchivoEPUB)
  {
    boolean wasAdded = false;
    if (archivoEPUBs.contains(aArchivoEPUB)) { return false; }
    ValidadorAccesibilidad existingValidadorAccesibilidad = aArchivoEPUB.getValidadorAccesibilidad();
    boolean isNewValidadorAccesibilidad = existingValidadorAccesibilidad != null && !this.equals(existingValidadorAccesibilidad);
    if (isNewValidadorAccesibilidad)
    {
      aArchivoEPUB.setValidadorAccesibilidad(this);
    }
    else
    {
      archivoEPUBs.add(aArchivoEPUB);
    }
    wasAdded = true;
    return wasAdded;
  }

  public boolean removeArchivoEPUB(ArchivoEPUB aArchivoEPUB)
  {
    boolean wasRemoved = false;
    //Unable to remove aArchivoEPUB, as it must always have a validadorAccesibilidad
    if (!this.equals(aArchivoEPUB.getValidadorAccesibilidad()))
    {
      archivoEPUBs.remove(aArchivoEPUB);
      wasRemoved = true;
    }
    return wasRemoved;
  }
  /* Code from template association_AddIndexControlFunctions */
  public boolean addArchivoEPUBAt(ArchivoEPUB aArchivoEPUB, int index)
  {  
    boolean wasAdded = false;
    if(addArchivoEPUB(aArchivoEPUB))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfArchivoEPUBs()) { index = numberOfArchivoEPUBs() - 1; }
      archivoEPUBs.remove(aArchivoEPUB);
      archivoEPUBs.add(index, aArchivoEPUB);
      wasAdded = true;
    }
    return wasAdded;
  }

  public boolean addOrMoveArchivoEPUBAt(ArchivoEPUB aArchivoEPUB, int index)
  {
    boolean wasAdded = false;
    if(archivoEPUBs.contains(aArchivoEPUB))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfArchivoEPUBs()) { index = numberOfArchivoEPUBs() - 1; }
      archivoEPUBs.remove(aArchivoEPUB);
      archivoEPUBs.add(index, aArchivoEPUB);
      wasAdded = true;
    } 
    else 
    {
      wasAdded = addArchivoEPUBAt(aArchivoEPUB, index);
    }
    return wasAdded;
  }
  /* Code from template association_SetOneToMany */
  public boolean setArchivoHTML(ArchivoHTML aArchivoHTML)
  {
    boolean wasSet = false;
    if (aArchivoHTML == null)
    {
      return wasSet;
    }

    ArchivoHTML existingArchivoHTML = archivoHTML;
    archivoHTML = aArchivoHTML;
    if (existingArchivoHTML != null && !existingArchivoHTML.equals(aArchivoHTML))
    {
      existingArchivoHTML.removeValidadorAccesibilidad(this);
    }
    archivoHTML.addValidadorAccesibilidad(this);
    wasSet = true;
    return wasSet;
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
      existingConversorFormato.removeValidadorAccesibilidad(this);
    }
    conversorFormato.addValidadorAccesibilidad(this);
    wasSet = true;
    return wasSet;
  }

  public void delete()
  {
    for(int i=archivoEPUBs.size(); i > 0; i--)
    {
      ArchivoEPUB aArchivoEPUB = archivoEPUBs.get(i - 1);
      aArchivoEPUB.delete();
    }
    ArchivoHTML placeholderArchivoHTML = archivoHTML;
    this.archivoHTML = null;
    if(placeholderArchivoHTML != null)
    {
      placeholderArchivoHTML.removeValidadorAccesibilidad(this);
    }
    ConversorFormato placeholderConversorFormato = conversorFormato;
    this.conversorFormato = null;
    if(placeholderConversorFormato != null)
    {
      placeholderConversorFormato.removeValidadorAccesibilidad(this);
    }
  }


  public String toString()
  {
    return super.toString() + "["+
            "resultado" + ":" + getResultado()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "herramienta" + "=" + (getHerramienta() != null ? !getHerramienta().equals(this)  ? getHerramienta().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
            "  " + "fechaValidacion" + "=" + (getFechaValidacion() != null ? !getFechaValidacion().equals(this)  ? getFechaValidacion().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
            "  " + "archivoHTML = "+(getArchivoHTML()!=null?Integer.toHexString(System.identityHashCode(getArchivoHTML())):"null") + System.getProperties().getProperty("line.separator") +
            "  " + "conversorFormato = "+(getConversorFormato()!=null?Integer.toHexString(System.identityHashCode(getConversorFormato())):"null");
  }
}