import cruds.*;
void main() {
    CrudProdutos crudProdutos = new CrudProdutos();
    CrudClientes crudClientes = new CrudClientes();
    CrudPedidos crudPedidos = new CrudPedidos();
    MegaLanchesService megaLanchesService = new MegaLanchesService();
    megaLanchesService.MegaLancheServiceInicio(crudProdutos, crudClientes, crudPedidos);
}