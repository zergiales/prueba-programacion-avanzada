
# CRC Cards – UML Associations (Mermaid for VSCode)

> Open this file in VSCode and use **Markdown Preview Mermaid Support** extension to render the diagrams.  
> Each block contains CRC cards (Class–Responsibility–Collaborator) as **flowchart** subgraphs and the association multiplicity as an edge label.

---

## 1) Persona ↔ Pasaporte (1 ↔ 1)

```mermaid
flowchart TB
  subgraph Persona[CRC: Persona]
    direction TB
    P_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Asignar/actualizar pasaporte<br/>• Mantener consistencia bidireccional"]
    P_collab["**Colaboradores**:<br/>• Pasaporte"]
  end

  subgraph Pasaporte[CRC: Pasaporte]
    direction TB
    Pa_resp["**Responsabilidades**:<br/>• Mantener identidad (número)<br/>• Enlazar/desenlazar titular<br/>• Mantener consistencia bidireccional"]
    Pa_collab["**Colaboradores**:<br/>• Persona"]
  end

  Persona ---|"1 ↔ 1"| Pasaporte
```

---

## 2) Departamento ↔ Profesor (1 ↔ 0..*)

```mermaid
flowchart TB
  subgraph Departamento[CRC: Departamento]
    direction TB
    D_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Agregar/remover profesores<br/>• Hacer cumplir reglas (capacidad, duplicados)"]
    D_collab["**Colaboradores**:<br/>• Profesor"]
  end

  subgraph Profesor[CRC: Profesor]
    direction TB
    Pr_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Asignarse a departamento<br/>• Mantener consistencia bidireccional"]
    Pr_collab["**Colaboradores**:<br/>• Departamento"]
  end

  Departamento ---|"1 ↔ 0..*"| Profesor
```

---

## 3) Estudiante ↔ Curso (0..* ↔ 0..*)

```mermaid
flowchart TB
  subgraph Estudiante[CRC: Estudiante]
    direction TB
    E_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Inscribirse en cursos<br/>• Evitar duplicados y mantener consistencia"]
    E_collab["**Colaboradores**:<br/>• Curso"]
  end

  subgraph Curso[CRC: Curso]
    direction TB
    C_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Agregar estudiantes<br/>• Evitar duplicados y mantener consistencia"]
    C_collab["**Colaboradores**:<br/>• Estudiante"]
  end

  Estudiante ---|"0..* ↔ 0..*"| Curso
```

---

## 4) Equipo ↔ Miembro (1 ↔ 2..5)

```mermaid
flowchart TB
  subgraph Equipo[CRC: Equipo]
    direction TB
    Eq_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Agregar/quitar miembros<br/>• Validar cardinalidad (2..5)"]
    Eq_collab["**Colaboradores**:<br/>• Miembro"]
  end

  subgraph Miembro[CRC: Miembro]
    direction TB
    M_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)"]
    M_collab["**Colaboradores**:<br/>• Equipo"]
  end

  Equipo ---|"1 ↔ 2..5"| Miembro
```

---

## 5) Persona ↔ Coche (0..1 ↔ 1)

```mermaid
flowchart TB
  subgraph Persona2[CRC: Persona]
    direction TB
    P2_resp["**Responsabilidades**:<br/>• Mantener identidad (nombre)<br/>• Asignar o liberar coche (0..1)<br/>• Mantener consistencia bidireccional"]
    P2_collab["**Colaboradores**:<br/>• Coche"]
  end

  subgraph Coche[CRC: Coche]
    direction TB
    Co_resp["**Responsabilidades**:<br/>• Mantener identidad (matrícula)<br/>• Tener siempre propietario (1)<br/>• Reasignación segura"]
    Co_collab["**Colaboradores**:<br/>• Persona"]
  end

  Persona2 ---|"0..1 ↔ 1"| Coche
```
