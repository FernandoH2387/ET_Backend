import api from './api';

// ==========================================
// 1. AUTENTICACIÓN Y SESIÓN (JWT)
// ==========================================

export const loginUsuario = async (correo, password) => {
    const response = await api.post('/auth/login', { correo, password });
    const { token, nombre, rol } = response.data;

    if (token) {
        localStorage.setItem('token', token);
        localStorage.setItem('nombre', nombre);
        localStorage.setItem('rol', rol);
    }

    return response.data;
};

export const registrarUsuario = async (nombre, correo, password) => {
    const response = await api.post('/auth/registro', { nombre, correo, password });
    const { token, nombre: nombreResp, rol } = response.data;

    if (token) {
        localStorage.setItem('token', token);
        localStorage.setItem('nombre', nombreResp);
        localStorage.setItem('rol', rol);
    }

    return response.data;
};

export const cerrarSesion = () => {
    localStorage.removeItem('token');
    localStorage.removeItem('nombre');
    localStorage.removeItem('rol');
};

// ==========================================
// 2. PRODUCTOS Y CATEGORÍAS
// ==========================================

export const obtenerProductos = async () => {
    const response = await api.get('/productos');
    return response.data;
};

export const obtenerProductoPorId = async (id) => {
    const response = await api.get(`/productos/${id}`);
    return response.data;
};

export const crearProducto = async (productoDTO) => {
    const response = await api.post('/productos', productoDTO);
    return response.data;
};

export const actualizarProducto = async (id, productoDTO) => {
    const response = await api.put(`/productos/${id}`, productoDTO);
    return response.data;
};

export const eliminarProducto = async (id) => {
    const response = await api.delete(`/productos/${id}`);
    return response.data;
};

export const obtenerCategorias = async () => {
    const response = await api.get('/categorias');
    return response.data;
};

// ==========================================
// 3. BOLETAS Y VENTAS
// ==========================================

export const emitirBoleta = async (items) => {
    // items tiene formato: [{ productoId: 1, cantidad: 2 }]
    const response = await api.post('/boletas', { items });
    return response.data;
};

export const obtenerTodasLasBoletas = async () => {
    const response = await api.get('/boletas');
    return response.data;
};

export const obtenerMisBoletas = async () => {
    const response = await api.get('/boletas/mis-boletas');
    return response.data;
};

// ==========================================
// 4. ADMINISTRACIÓN DE USUARIOS (SOLO ADMIN)
// ==========================================

export const obtenerUsuarios = async () => {
    const response = await api.get('/usuarios');
    return response.data;
};

export const cambiarRolUsuario = async (id, nuevoRol) => {
    const response = await api.put(`/usuarios/${id}/rol`, { rol: nuevoRol });
    return response.data;
};

export const eliminarUsuario = async (id) => {
    const response = await api.delete(`/usuarios/${id}`);
    return response.data;
};