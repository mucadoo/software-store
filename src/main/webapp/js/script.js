/* =============================================================================
 Geral
 ========================================================================== */

$('#body-section').fadeIn(400, function () {
    initCommon();
    initDashboard();
    initMenu();
});

$.ajaxSetup({
    beforeSend: function () {
        $("body").addClass("loading");
    },
    complete: function () {
        $("body").removeClass("loading");
    },
    error: function (xhr, status, error) {
        var html = xhr.responseText;
        var msg = $(html).find("b:contains('message')").parent().text().slice(("message").length);
        var desc = $(html).find("b:contains('description')").parent().text().slice(("description").length);
        var exception = $(html).find("b:contains('exception')").parent().next().html();
        alert("Error\nMessage: " + msg + "\nDesciption: " + desc + "\nException: " + exception);
    }
});

$('#addBackBtn').click(function () {
    if ($('#product-form').size()) {
        $('#product-form').trigger("reset");
        $('#action').val("addProduct");
        $('#boxText').text("Adicionar Produto");
    } else if ($('#client-form').size()) {
        $('#client-form').trigger("reset");
        $('#action').val("addClient");
        $('#boxText').text("Adicionar Cliente");
    } else {
        $('#order-form').trigger("reset");
        $("#order-form select").trigger("liszt:updated");
        $('#action').val("addOrder");
        $('#boxText').text("Adicionar Pedido");
        $(".chzn-choices li").remove();
    }
    $('#addBackBtn').hide();
    return false;
});

jQuery.extend(jQuery.validator.messages, {
    required: "Este campo é obrigatório.",
    remote: "Please fix this field.",
    email: "Por favor insira um endereço de e-mail válido.",
    url: "Please enter a valid URL.",
    date: "Please enter a valid date.",
    dateISO: "Please enter a valid date (ISO).",
    number: "Please enter a valid number.",
    digits: "Please enter only digits.",
    creditcard: "Please enter a valid credit card number.",
    equalTo: "Please enter the same value again.",
    accept: "Please enter a value with a valid extension.",
    maxlength: jQuery.validator.format("Please enter no more than {0} characters."),
    minlength: jQuery.validator.format("Please enter at least {0} characters."),
    rangelength: jQuery.validator.format("Please enter a value between {0} and {1} characters long."),
    range: jQuery.validator.format("Please enter a value between {0} and {1}."),
    max: jQuery.validator.format("Please enter a value less than or equal to {0}."),
    min: jQuery.validator.format("Please enter a value greater than or equal to {0}.")
});


/* =============================================================================
 Login
 ========================================================================== */

$("#login-form").validate({
    submitHandler: function () {
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#login-form").serialize()
        }).done(function (msg) {
            if (msg.trim() == "true") {
                location.reload();
            } else {
                alert("Nome de usuário ou senha incorretos!");
            }
        });
    }
});

/* =============================================================================
 Produto
 ========================================================================== */

$("#product-form").validate({
    submitHandler: function () {
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#product-form").serialize()
        }).done(function (msg) {
            alert("Produto salvo com sucesso!");
            location.reload();
        });
    }
});

$(".editProduct").click(function () {
    var id = $(this).parent().parent().attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: {action: "buscaProduto", id: id}
    }).done(function (msg) {
        var produto = JSON.parse(msg);
        $('#idProduto').val(id);
        $('#textNome').val(produto.nome);
        $('#textDesc').val(produto.desc);
        $('#textPreco').val(produto.preco.replace(".", ","));
        $('#textEstoque').val(produto.estoque.qtde);
        $('#boxText').text("Editar Produto");
        $('#addBackBtn').show();
        $('#action').val("editProduct");
    });
});

$(".delProduct").click(function () {
    if (confirm("Tem certeza que deseja excluir este produto?")) {
        var id = $(this).parent().parent().attr("id");
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: {action: "delProduct", id: id}
        }).done(function (msg) {
            alert('Produto deletado com sucesso!');
            location.reload();
        });
    }
});

/* =============================================================================
 Cliente
 ========================================================================== */

$("#client-form").validate({
    submitHandler: function () {
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#client-form").serialize()
        }).done(function (msg) {
            alert("Cliente salvo com sucesso!");
            location.reload();
        });
    }
});

$(".editClient").click(function () {
    var id = $(this).parent().parent().attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: {action: "buscaCliente", id: id}
    }).done(function (msg) {
        var cliente = JSON.parse(msg);
        $('#idCliente').val(id);
        $('#textNome').val(cliente.nome);
        $('#textTelefone').val(cliente.tel);
        $('#textEmail').val(cliente.email);
        $('#textCpfCnpj').val(cliente.cpf_cnpj);
        $('#boxText').text("Editar Cliente");
        $('#addBackBtn').show();
        $('#action').val("editClient");
    });
});

$(".delClient").click(function () {
    if (confirm("Tem certeza que deseja excluir este cliente?")) {
        var id = $(this).parent().parent().attr("id");
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: {action: "delClient", id: id}
        }).done(function (msg) {
            alert('Cliente deletado com sucesso!');
            location.reload();
        });
    }
});

/* =============================================================================
 Pedido
 ========================================================================== */

function getSelBase(id, value) {
    return '<li class="search-choice" id="' + id + '"><span>' + value + '</span><a class="search-choice-close"></a></li>';
}

$('#adcProduto').click(function () {
    var qtde = parseInt($("#textQtde").val());
    var idProd = $("#cmbProd option:selected").val();
    var prodName = $("#cmbProd option:selected").text();
    var prodText = prodName + " x " + qtde;
    var totalProd = $("#cmbProd option:selected").attr("preco") * qtde;
    var newId = idProd + "-" + qtde;
    var estoque = $("#action").val() == "editOrder" ? $("#cmbProd option:selected").attr("qtdeDisp") : $("#cmbProd option:selected").attr("qtde");
    var exists = null;
    var qtdeAnt = 0;
    $(".search-choice").each(function () {
        if ($(this).attr("id").split("-")[0] == idProd) {
            exists = $(this);
            qtdeAnt = parseInt($(this).attr("id").split("-")[1]);
        }
    });
    if (qtdeAnt + qtde > estoque) {
        alert("Só existem " + estoque + " unidades desse produto em estoque!");
    } else if (exists != null) {
        $(exists).attr("id", idProd + "-" + (qtdeAnt + qtde));
        $(exists).children("span").text(prodName + " x " + (qtdeAnt + qtde));
        $("#txtValParcial").val(parseFloat($("#txtValParcial").val()) + totalProd);
    } else {
        $("#txtValParcial").val(parseFloat($("#txtValParcial").val()) + totalProd);
        $(".chzn-choices").append(getSelBase(newId, prodText));
    }
});

$(".search-choice-close").live("click", function () {
    var id = $(this).parent().attr("id").split("-")[0];
    var qtde = $(this).parent().attr("id").split("-")[1];
    var preco = $("#cmbProd option[value='" + id + "']").attr("preco");
    $("#txtValParcial").val($("#txtValParcial").val() - (qtde * preco));
    $(this).parent().remove();
});

$("#order-form").validate({
    submitHandler: function () {
        $("#itens").val("");
        $(".chzn-choices li").each(function () {
            $("#itens").val($("#itens").val() + $(this).attr("id") + "_");
        });
        $("#itens").val($("#itens").val().substr(0, $("#itens").val().length - 1));
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#order-form").serialize()
        }).done(function (msg) {
            alert("Pedido salvo com sucesso!");
            location.reload();
        });
    }
});

$(".editOrder").click(function () {
    var id = $(this).closest("section").attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: {action: "buscaPedido", id: id}
    }).done(function (msg) {
        var pedido = JSON.parse(msg);
        $(".chzn-choices li").remove();
        $('#boxText').text("Editar Pedido");
        $("#idPedido").val(id);
        if ($("#action").val() == "finOrder") {
            $("#order-form fieldset:eq(1)").hide(function () {
                $("#order-form fieldset:eq(0)").show();
            });
        }
        $("#action").val("editOrder");
        $("#cmbCli").val(pedido.cliente.id).trigger("liszt:updated");
        $("#cmbProd option").each(function () {
            $(this).attr("qtdeDisp", $(this).attr("qtde"));
        });
        $.each(pedido.items, function () {
            $(".chzn-choices").append(getSelBase(this.produto.id + "-" + this.quantidade, this.produto.nome + " (" + this.produto.preco + ")" + " x " + this.quantidade));
            var cmb = $("#cmbProd option[value='" + this.produto.id + "']");
            $(cmb).attr("qtdeDisp", parseInt($(cmb).attr("qtde")) + parseInt(this.quantidade));
        });
        $("#txtValParcial").val(pedido.valTotal);
        $('#addBackBtn').show();
    });
});

$(".finalOrder").click(function () {
    $("#idPedido").val($(this).closest("section").attr("id"));
    $("#txtValTotal").val($(this).closest("section").attr("total"));
    $("#order-form fieldset:eq(0)").hide(function () {
        $("#order-form fieldset:eq(1)").show();
        $('#boxText').text("Finalizar Pedido");
    });
    $("#action").val("finOrder");
    $("#cmbPagto").val("").trigger("liszt:updated");
});

$('#backFinal').click(function () {
    $("#order-form fieldset:eq(1)").hide(function () {
        $("#order-form fieldset:eq(0)").show();
        $('#boxText').text("Adicionar Pedido");
    });
    $("#action").val("addOrder");
    return false;
});