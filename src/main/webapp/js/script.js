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
        alert("Error\nMessage: " + msg + "\nDescription: " + desc + "\nException: " + exception);
    }
});

$('#addBackBtn').click(function () {
    if ($('#product-form').size()) {
        $('#product-form').trigger("reset");
        $('#action').val("addProduct");
        $('#boxText').text("Add Product");
    } else if ($('#client-form').size()) {
        $('#client-form').trigger("reset");
        $('#action').val("addClient");
        $('#boxText').text("Add Client");
    } else {
        $('#order-form').trigger("reset");
        $("#order-form select").trigger("liszt:updated");
        $('#action').val("addOrder");
        $('#boxText').text("Add Order");
        $(".chzn-choices li").remove();
    }
    $('#addBackBtn').hide();
    return false;
});

jQuery.extend(jQuery.validator.messages, {
    required: "This field is required.",
    remote: "Please fix this field.",
    email: "Please enter a valid email address.",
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
                alert("Incorrect username or password!");
            }
        });
    }
});

/* =============================================================================
 Product
 ========================================================================== */

$("#product-form").validate({
    submitHandler: function () {
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#product-form").serialize()
        }).done(function (msg) {
            alert("Product saved successfully!");
            location.reload();
        });
    }
});

$(".editProduct").click(function () {
    var id = $(this).parent().parent().attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: { action: "searchProduct", id: id }
    }).done(function (msg) {
        var product = JSON.parse(msg);
        $('#productId').val(id);
        $('#textName').val(product.name);
        $('#textDescription').val(product.description);
        $('#textPrice').val(product.price.replace(".", ","));
        $('#textStock').val(product.stock.quantity);
        $('#boxText').text("Edit Product");
        $('#addBackBtn').show();
        $('#action').val("editProduct");
    });
});

$(".deleteProduct").click(function () {
    if (confirm("Are you sure you want to delete this product?")) {
        var id = $(this).parent().parent().attr("id");
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: { action: "deleteProduct", id: id }
        }).done(function (msg) {
            alert('Product deleted successfully!');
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
            alert("Client saved successfully!");
            location.reload();
        });
    }
});

$(".editClient").click(function () {
    var id = $(this).parent().parent().attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: { action: "searchClient", id: id }
    }).done(function (msg) {
        var client = JSON.parse(msg);
        $('#clientId').val(id);
        $('#textName').val(client.name);
        $('#textPhone').val(client.phone);
        $('#textEmail').val(client.email);
        $('#textCpfCnpj').val(client.cpfCnpj);
        $('#boxText').text("Edit Client");
        $('#addBackBtn').show();
        $('#action').val("editClient");
    });
});

$(".deleteClient").click(function () {
    if (confirm("Are you sure you want to delete this client?")) {
        var id = $(this).parent().parent().attr("id");
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: { action: "deleteClient", id: id }
        }).done(function (msg) {
            alert('Client deleted successfully!');
            location.reload();
        });
    }
});

/* =============================================================================
 Order
 ========================================================================== */

function getSelBase(id, value) {
    return '<li class="search-choice" id="' + id + '"><span>' + value + '</span><a class="search-choice-close"></a></li>';
}

$('#addProduct').click(function () {
    var quantity = parseInt($("#textQuantity").val());
    var productId = $("#cmbProd option:selected").val();
    var productName = $("#cmbProd option:selected").text();
    var productText = productName + " x " + quantity;
    var totalProduct = $("#cmbProd option:selected").attr("price") * quantity;
    var newId = productId + "-" + quantity;
    var stock = $("#action").val() == "editOrder" ? $("#cmbProd option:selected").attr("availableQuantity") : $("#cmbProd option:selected").attr("quantity");
    var exists = null;
    var prevQuantity = 0;
    $(".search-choice").each(function () {
        if ($(this).attr("id").split("-")[0] == productId) {
            exists = $(this);
            prevQuantity = parseInt($(this).attr("id").split("-")[1]);
        }
    });
    if (prevQuantity + quantity > stock) {
        alert("Only " + stock + " units of this product are available in stock!");
    } else if (exists != null) {
        $(exists).attr("id", productId + "-" + (prevQuantity + quantity));
        $(exists).children("span").text(productName + " x " + (prevQuantity + quantity));
        $("#txtPartialValue").val(parseFloat($("#txtPartialValue").val()) + totalProduct);
    } else {
        $("#txtPartialValue").val(parseFloat($("#txtPartialValue").val()) + totalProduct);
        $(".chzn-choices").append(getSelBase(newId, productText));
    }
});

$(".search-choice-close").live("click", function () {
    var id = $(this).parent().attr("id").split("-")[0];
    var quantity = $(this).parent().attr("id").split("-")[1];
    var price = $("#cmbProd option[value='" + id + "']").attr("price");
    $("#txtPartialValue").val($("#txtPartialValue").val() - (quantity * price));
    $(this).parent().remove();
});

$("#order-form").validate({
    submitHandler: function () {
        $("#items").val("");
        $(".chzn-choices li").each(function () {
            $("#items").val($("#items").val() + $(this).attr("id") + "_");
        });
        $("#items").val($("#items").val().substr(0, $("#items").val().length - 1));
        $.ajax({
            method: "POST",
            url: "FrontControllerServlet",
            data: $("#order-form").serialize()
        }).done(function (msg) {
            alert("Order saved successfully!");
            location.reload();
        });
    }
});

$(".editOrder").click(function () {
    var id = $(this).closest("section").attr("id");
    $.ajax({
        method: "POST",
        url: "FrontControllerServlet",
        data: { action: "searchOrder", id: id }
    }).done(function (msg) {
        var order = JSON.parse(msg);
        $(".chzn-choices li").remove();
        $('#boxText').text("Edit Order");
        $("#orderId").val(id);
        if ($("#action").val() == "finOrder") {
            $("#order-form fieldset:eq(1)").hide(function () {
                $("#order-form fieldset:eq(0)").show();
            });
        }
        $("#action").val("editOrder");
        $("#cmbCli").val(order.client.id).trigger("liszt:updated");
        $("#cmbProd option").each(function () {
            $(this).attr("availableQuantity", $(this).attr("quantity"));
        });
        $.each(order.items, function () {
            $(".chzn-choices").append(getSelBase(this.product.id + "-" + this.quantity, this.product.name + " (" + this.product.price + ")" + " x " + this.quantity));
            var cmb = $("#cmbProd option[value='" + this.product.id + "']");
            $(cmb).attr("availableQuantity", parseInt($(cmb).attr("quantity")) + parseInt(this.quantity));
        });
        $("#txtPartialValue").val(order.totalValue);
        $('#addBackBtn').show();
    });
});

$(".finalOrder").click(function () {
    $("#orderId").val($(this).closest("section").attr("id"));
    $("#txtTotalValue").val($(this).closest("section").attr("total"));
    $("#order-form fieldset:eq(0)").hide(function () {
        $("#order-form fieldset:eq(1)").show();
        $('#boxText').text("Finalize Order");
    });
    $("#action").val("finOrder");
    $("#cmbPayment").val("").trigger("liszt:updated");
});

$('#backFinal').click(function () {
    $("#order-form fieldset:eq(1)").hide(function () {
        $("#order-form fieldset:eq(0)").show();
        $('#boxText').text("Add Order");
    });
    $("#action").val("addOrder");
    return false;
});
