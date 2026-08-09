# EcoFide - Data Structures Management System

Academic Java project focused on the practical implementation of **data structures** through a recycling workflow. The system manages waste registration, processing and distribution while applying custom linked structures, stacks and queues.

## Project Overview

EcoFide simulates the lifecycle of recyclable waste from registration to the creation and distribution of recycled products.

The project was developed to apply fundamental data-structure concepts in a functional Java application, using custom nodes and linked structures instead of relying only on prebuilt collections.

## Main Features

- Register recyclable waste
- Store registered waste in a custom linked list
- Manage waste using a **stack (LIFO)**
- Transfer waste from the stack to a **queue (FIFO)**
- Process queued waste into recycled products
- Store recycled products in a custom linked list
- Register product distributions
- Display waste, products and distributions
- Validate user input through dialog-based interactions

## Data Structures Implemented

| Structure | Use in the project |
|---|---|
| Linked List | Storage of waste, recycled products and distributions |
| Stack (LIFO) | Management of recently registered waste |
| Queue (FIFO) | Processing order for recyclable waste |
| Custom Nodes | Manual linking of domain objects inside each structure |

## Technologies

- Java 21
- Object-Oriented Programming
- Custom linked data structures
- Java Swing / JOptionPane
- NetBeans
- Apache Ant

## Project Structure

```text
src/ecofide/
├── Principal.java
├── EcoFideService.java
├── Residuo.java
├── ProductoReciclado.java
├── Distribucion.java
├── NodoResiduo.java
├── NodoProducto.java
├── NodoDistribucion.java
├── ListaResiduos.java
├── ListaProductos.java
├── ListaDistribuciones.java
├── PilaResiduos.java
└── ColaResiduos.java
```

## Processing Flow

```text
Waste registration
      ↓
Linked list + Stack (LIFO)
      ↓
Transfer to Queue (FIFO)
      ↓
Waste processing
      ↓
Recycled product
      ↓
Distribution registration
```

## Skills Applied

- Data Structures
- Linked Lists
- Stacks and Queues
- Object-Oriented Programming
- Encapsulation
- Node-based structures
- Input validation
- Modular software design
- Problem solving

## How to Run

1. Clone or download the repository.
2. Open the project in NetBeans.
3. Make sure Java 21 is installed and configured.
4. Run `src/ecofide/Principal.java`.

## Academic Context

Academic project developed as part of university coursework in **Data Structures** at Universidad Fidélitas.

This repository is maintained by **Náraly Monge Contreras** as part of her software development and data science portfolio.

---

**Náraly Monge Contreras**  
Data Science | Software Development | Databases | Artificial Intelligence
