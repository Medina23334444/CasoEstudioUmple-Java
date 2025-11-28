/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/


import java.util.*;

// line 66 "model.ump"
// line 109 "model.ump"
public class ConversorFormato
{

  //------------------------
  // ENUMERATIONS
  //------------------------

  public enum Herramienta { WAVE, EPUBCHECK }

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //ConversorFormato Attributes
  private String formatoDestino;
  private LocalDate fechaConversion;
  private float tiempoEjecucion;

  //ConversorFormato Associations
  private DocumentoPDF documentoPDF;
  private List<ValidadorAccesibilidad> validadorAccesibilidads;
  private ArchivoEPUB archivoEPUB;
  private List<ArchivoHTML> archivoHTMLs;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public ConversorFormato(String aFormatoDestino, LocalDate aFechaConversion, float aTiempoEjecucion, DocumentoPDF aDocumentoPDF)
  {
    formatoDestino = aFormatoDestino;
    fechaConversion = aFechaConversion;
    tiempoEjecucion = aTiempoEjecucion;
    if (aDocumentoPDF == null || aDocumentoPDF.getConversorFormato() != null)
    {
      throw new RuntimeException("Unable to create ConversorFormato due to aDocumentoPDF. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    documentoPDF = aDocumentoPDF;
    validadorAccesibilidads = new ArrayList<ValidadorAccesibilidad>();
    archivoHTMLs = new ArrayList<ArchivoHTML>();
  }

  public ConversorFormato(String aFormatoDestino, LocalDate aFechaConversion, float aTiempoEjecucion, String aNombreArchivoForDocumentoPDF, String aRutaArchivoForDocumentoPDF, float aTamanioForDocumentoPDF, String aVersionForDocumentoPDF, int aNumeroPaginasForDocumentoPDF, EstadoDocumento aEstadoForDocumentoPDF, String aTipoContenidoForDocumentoPDF, boolean aTieneEtiquetasForDocumentoPDF)
  {
    formatoDestino = aFormatoDestino;
    fechaConversion = aFechaConversion;
    tiempoEjecucion = aTiempoEjecucion;
    documentoPDF = new DocumentoPDF(aNombreArchivoForDocumentoPDF, aRutaArchivoForDocumentoPDF, aTamanioForDocumentoPDF, aVersionForDocumentoPDF, aNumeroPaginasForDocumentoPDF, aEstadoForDocumentoPDF, aTipoContenidoForDocumentoPDF, aTieneEtiquetasForDocumentoPDF, this);
    validadorAccesibilidads = new ArrayList<ValidadorAccesibilidad>();
    archivoHTMLs = new ArrayList<ArchivoHTML>();
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setFormatoDestino(String aFormatoDestino)
  {
    boolean wasSet = false;
    formatoDestino = aFormatoDestino;
    wasSet = true;
    return wasSet;
  }

  public boolean setFechaConversion(LocalDate aFechaConversion)
  {
    boolean wasSet = false;
    fechaConversion = aFechaConversion;
    wasSet = true;
    return wasSet;
  }

  public boolean setTiempoEjecucion(float aTiempoEjecucion)
  {
    boolean wasSet = false;
    tiempoEjecucion = aTiempoEjecucion;
    wasSet = true;
    return wasSet;
  }

  public String getFormatoDestino()
  {
    return formatoDestino;
  }

  public LocalDate getFechaConversion()
  {
    return fechaConversion;
  }

  public float getTiempoEjecucion()
  {
    return tiempoEjecucion;
  }
  /* Code from template association_GetOne */
  public DocumentoPDF getDocumentoPDF()
  {
    return documentoPDF;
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
  public ArchivoEPUB getArchivoEPUB()
  {
    return archivoEPUB;
  }

  public boolean hasArchivoEPUB()
  {
    boolean has = archivoEPUB != null;
    return has;
  }
  /* Code from template association_GetMany */
  public ArchivoHTML getArchivoHTML(int index)
  {
    ArchivoHTML aArchivoHTML = archivoHTMLs.get(index);
    return aArchivoHTML;
  }

  public List<ArchivoHTML> getArchivoHTMLs()
  {
    List<ArchivoHTML> newArchivoHTMLs = Collections.unmodifiableList(archivoHTMLs);
    return newArchivoHTMLs;
  }

  public int numberOfArchivoHTMLs()
  {
    int number = archivoHTMLs.size();
    return number;
  }

  public boolean hasArchivoHTMLs()
  {
    boolean has = archivoHTMLs.size() > 0;
    return has;
  }

  public int indexOfArchivoHTML(ArchivoHTML aArchivoHTML)
  {
    int index = archivoHTMLs.indexOf(aArchivoHTML);
    return index;
  }
  /* Code from template association_MinimumNumberOfMethod */
  public static int minimumNumberOfValidadorAccesibilidads()
  {
    return 0;
  }
  /* Code from template association_AddManyToOne */
  public ValidadorAccesibilidad addValidadorAccesibilidad(Herramienta aHerramienta, String aResultado, LocalDate aFechaValidacion, ArchivoHTML aArchivoHTML)
  {
    return new ValidadorAccesibilidad(aHerramienta, aResultado, aFechaValidacion, aArchivoHTML, this);
  }

  public boolean addValidadorAccesibilidad(ValidadorAccesibilidad aValidadorAccesibilidad)
  {
    boolean wasAdded = false;
    if (validadorAccesibilidads.contains(aValidadorAccesibilidad)) { return false; }
    ConversorFormato existingConversorFormato = aValidadorAccesibilidad.getConversorFormato();
    boolean isNewConversorFormato = existingConversorFormato != null && !this.equals(existingConversorFormato);
    if (isNewConversorFormato)
    {
      aValidadorAccesibilidad.setConversorFormato(this);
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
    //Unable to remove aValidadorAccesibilidad, as it must always have a conversorFormato
    if (!this.equals(aValidadorAccesibilidad.getConversorFormato()))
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
  /* Code from template association_SetOptionalOneToOne */
  public boolean setArchivoEPUB(ArchivoEPUB aNewArchivoEPUB)
  {
    boolean wasSet = false;
    if (archivoEPUB != null && !archivoEPUB.equals(aNewArchivoEPUB) && equals(archivoEPUB.getConversorFormato()))
    {
      //Unable to setArchivoEPUB, as existing archivoEPUB would become an orphan
      return wasSet;
    }

    archivoEPUB = aNewArchivoEPUB;
    ConversorFormato anOldConversorFormato = aNewArchivoEPUB != null ? aNewArchivoEPUB.getConversorFormato() : null;

    if (!this.equals(anOldConversorFormato))
    {
      if (anOldConversorFormato != null)
      {
        anOldConversorFormato.archivoEPUB = null;
      }
      if (archivoEPUB != null)
      {
        archivoEPUB.setConversorFormato(this);
      }
    }
    wasSet = true;
    return wasSet;
  }
  /* Code from template association_MinimumNumberOfMethod */
  public static int minimumNumberOfArchivoHTMLs()
  {
    return 0;
  }
  /* Code from template association_AddManyToOne */
  public ArchivoHTML addArchivoHTML(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aEtiquetasSemanticas, String aNivelAccesibilidad, int aCantidadEtiquetas, String aLenguajeHTML)
  {
    return new ArchivoHTML(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado, aEtiquetasSemanticas, aNivelAccesibilidad, aCantidadEtiquetas, aLenguajeHTML, this);
  }

  public boolean addArchivoHTML(ArchivoHTML aArchivoHTML)
  {
    boolean wasAdded = false;
    if (archivoHTMLs.contains(aArchivoHTML)) { return false; }
    ConversorFormato existingConversorFormato = aArchivoHTML.getConversorFormato();
    boolean isNewConversorFormato = existingConversorFormato != null && !this.equals(existingConversorFormato);
    if (isNewConversorFormato)
    {
      aArchivoHTML.setConversorFormato(this);
    }
    else
    {
      archivoHTMLs.add(aArchivoHTML);
    }
    wasAdded = true;
    return wasAdded;
  }

  public boolean removeArchivoHTML(ArchivoHTML aArchivoHTML)
  {
    boolean wasRemoved = false;
    //Unable to remove aArchivoHTML, as it must always have a conversorFormato
    if (!this.equals(aArchivoHTML.getConversorFormato()))
    {
      archivoHTMLs.remove(aArchivoHTML);
      wasRemoved = true;
    }
    return wasRemoved;
  }
  /* Code from template association_AddIndexControlFunctions */
  public boolean addArchivoHTMLAt(ArchivoHTML aArchivoHTML, int index)
  {  
    boolean wasAdded = false;
    if(addArchivoHTML(aArchivoHTML))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfArchivoHTMLs()) { index = numberOfArchivoHTMLs() - 1; }
      archivoHTMLs.remove(aArchivoHTML);
      archivoHTMLs.add(index, aArchivoHTML);
      wasAdded = true;
    }
    return wasAdded;
  }

  public boolean addOrMoveArchivoHTMLAt(ArchivoHTML aArchivoHTML, int index)
  {
    boolean wasAdded = false;
    if(archivoHTMLs.contains(aArchivoHTML))
    {
      if(index < 0 ) { index = 0; }
      if(index > numberOfArchivoHTMLs()) { index = numberOfArchivoHTMLs() - 1; }
      archivoHTMLs.remove(aArchivoHTML);
      archivoHTMLs.add(index, aArchivoHTML);
      wasAdded = true;
    } 
    else 
    {
      wasAdded = addArchivoHTMLAt(aArchivoHTML, index);
    }
    return wasAdded;
  }

  public void delete()
  {
    DocumentoPDF existingDocumentoPDF = documentoPDF;
    documentoPDF = null;
    if (existingDocumentoPDF != null)
    {
      existingDocumentoPDF.delete();
    }
    for(int i=validadorAccesibilidads.size(); i > 0; i--)
    {
      ValidadorAccesibilidad aValidadorAccesibilidad = validadorAccesibilidads.get(i - 1);
      aValidadorAccesibilidad.delete();
    }
    ArchivoEPUB existingArchivoEPUB = archivoEPUB;
    archivoEPUB = null;
    if (existingArchivoEPUB != null)
    {
      existingArchivoEPUB.delete();
    }
    for(int i=archivoHTMLs.size(); i > 0; i--)
    {
      ArchivoHTML aArchivoHTML = archivoHTMLs.get(i - 1);
      aArchivoHTML.delete();
    }
  }


  public String toString()
  {
    return super.toString() + "["+
            "formatoDestino" + ":" + getFormatoDestino()+ "," +
            "tiempoEjecucion" + ":" + getTiempoEjecucion()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "fechaConversion" + "=" + (getFechaConversion() != null ? !getFechaConversion().equals(this)  ? getFechaConversion().toString().replaceAll("  ","    ") : "this" : "null") + System.getProperties().getProperty("line.separator") +
            "  " + "documentoPDF = "+(getDocumentoPDF()!=null?Integer.toHexString(System.identityHashCode(getDocumentoPDF())):"null") + System.getProperties().getProperty("line.separator") +
            "  " + "archivoEPUB = "+(getArchivoEPUB()!=null?Integer.toHexString(System.identityHashCode(getArchivoEPUB())):"null");
  }
}