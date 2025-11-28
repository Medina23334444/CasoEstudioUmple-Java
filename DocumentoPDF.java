/*PLEASE DO NOT EDIT THIS CODE*/
/*This code was generated using the UMPLE 1.35.0.7523.c616a4dce modeling language!*/



// line 23 "model.ump"
// line 84 "model.ump"
public class DocumentoPDF extends Documento
{

  //------------------------
  // MEMBER VARIABLES
  //------------------------

  //DocumentoPDF Attributes
  private String tipoContenido;
  private boolean tieneEtiquetas;

  //DocumentoPDF Associations
  private ConversorFormato conversorFormato;

  //------------------------
  // CONSTRUCTOR
  //------------------------

  public DocumentoPDF(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aTipoContenido, boolean aTieneEtiquetas, ConversorFormato aConversorFormato)
  {
    super(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado);
    tipoContenido = aTipoContenido;
    tieneEtiquetas = aTieneEtiquetas;
    if (aConversorFormato == null || aConversorFormato.getDocumentoPDF() != null)
    {
      throw new RuntimeException("Unable to create DocumentoPDF due to aConversorFormato. See https://manual.umple.org?RE002ViolationofAssociationMultiplicity.html");
    }
    conversorFormato = aConversorFormato;
  }

  public DocumentoPDF(String aNombreArchivo, String aRutaArchivo, float aTamanio, String aVersion, int aNumeroPaginas, EstadoDocumento aEstado, String aTipoContenido, boolean aTieneEtiquetas, String aFormatoDestinoForConversorFormato, LocalDate aFechaConversionForConversorFormato, float aTiempoEjecucionForConversorFormato)
  {
    super(aNombreArchivo, aRutaArchivo, aTamanio, aVersion, aNumeroPaginas, aEstado);
    tipoContenido = aTipoContenido;
    tieneEtiquetas = aTieneEtiquetas;
    conversorFormato = new ConversorFormato(aFormatoDestinoForConversorFormato, aFechaConversionForConversorFormato, aTiempoEjecucionForConversorFormato, this);
  }

  //------------------------
  // INTERFACE
  //------------------------

  public boolean setTipoContenido(String aTipoContenido)
  {
    boolean wasSet = false;
    tipoContenido = aTipoContenido;
    wasSet = true;
    return wasSet;
  }

  public boolean setTieneEtiquetas(boolean aTieneEtiquetas)
  {
    boolean wasSet = false;
    tieneEtiquetas = aTieneEtiquetas;
    wasSet = true;
    return wasSet;
  }

  public String getTipoContenido()
  {
    return tipoContenido;
  }

  public boolean getTieneEtiquetas()
  {
    return tieneEtiquetas;
  }
  /* Code from template attribute_IsBoolean */
  public boolean isTieneEtiquetas()
  {
    return tieneEtiquetas;
  }
  /* Code from template association_GetOne */
  public ConversorFormato getConversorFormato()
  {
    return conversorFormato;
  }

  public void delete()
  {
    ConversorFormato existingConversorFormato = conversorFormato;
    conversorFormato = null;
    if (existingConversorFormato != null)
    {
      existingConversorFormato.delete();
    }
    super.delete();
  }


  public String toString()
  {
    return super.toString() + "["+
            "tipoContenido" + ":" + getTipoContenido()+ "," +
            "tieneEtiquetas" + ":" + getTieneEtiquetas()+ "]" + System.getProperties().getProperty("line.separator") +
            "  " + "conversorFormato = "+(getConversorFormato()!=null?Integer.toHexString(System.identityHashCode(getConversorFormato())):"null");
  }
}